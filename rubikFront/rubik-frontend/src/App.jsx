import { useState } from "react";
import axios from "axios";
import "./App.css";

const colors = {
  w: "white",
  y: "yellow",
  r: "red",
  o: "orange",
  g: "green",
  b: "blue"
};

const colorLabels = {
  w: "White",
  y: "Yellow",
  r: "Red",
  o: "Orange",
  g: "Green",
  b: "Blue"
};

const colorOrder = ["w", "y", "r", "o", "g", "b"];

const centers = [4, 13, 22, 31, 40, 49];

const solvedCube = [
  ...Array(9).fill("w"),
  ...Array(9).fill("r"),
  ...Array(9).fill("g"),
  ...Array(9).fill("y"),
  ...Array(9).fill("o"),
  ...Array(9).fill("b")
];

function Sticker({ color, isCenter, justChanged, onClick }) {
  return (
    <div
      className={
        "sticker" +
        (isCenter ? " center" : "") +
        (justChanged ? " just-changed" : "")
      }
      onClick={isCenter ? undefined : onClick}
      title={isCenter ? `${colorLabels[color]} (fixed)` : colorLabels[color]}
      style={{ backgroundColor: colors[color] }}
    />
  );
}

function Face({ cube, start, onStickerClick, justChangedIndex }) {
  return (
    <div className="face">
      {cube.slice(start, start + 9).map((color, index) => {
        const absoluteIndex = start + index;
        return (
          <Sticker
            key={absoluteIndex}
            color={color}
            isCenter={centers.includes(absoluteIndex)}
            justChanged={justChangedIndex === absoluteIndex}
            onClick={() => onStickerClick(absoluteIndex)}
          />
        );
      })}
    </div>
  );
}

function App() {
  const [cube, setCube] = useState(solvedCube);
  const [solution, setSolution] = useState([]);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);
  const [lastChanged, setLastChanged] = useState(null);

  function handleStickerClick(index) {
    if (centers.includes(index)) {
      return;
    }

    const current = cube[index];
    const nextIndex = (colorOrder.indexOf(current) + 1) % colorOrder.length;
    const newCube = [...cube];
    newCube[index] = colorOrder[nextIndex];

    setCube(newCube);
    setLastChanged(index);
    setError("");

    // clear the pulse animation flag shortly after so it can retrigger
    window.setTimeout(() => {
      setLastChanged((current) => (current === index ? null : current));
    }, 250);
  }

  const counts = { w: 0, y: 0, r: 0, o: 0, g: 0, b: 0 };
  cube.forEach((color) => {
    counts[color]++;
  });

  function isValidCube() {
    return colorOrder.every((c) => counts[c] === 9);
  }

  const cubeIsValid = isValidCube();

  const solveCube = async () => {
    if (!cubeIsValid) {
      setError("Each color must appear exactly 9 times.");
      return;
    }

    setError("");
    setLoading(true);
    setSolution([]);

    try {
      const response = await axios.post("http://localhost:8080/cube/solve", {
        state: cube.join("")
      });

      setSolution(response.data.solution);
    } catch (err) {
      console.error(err);
      setError("Couldn't reach the solver. Is the server running?");
    } finally {
      setLoading(false);
    }
  };

  function resetCube() {
    setCube(solvedCube);
    setSolution([]);
    setError("");
    setLastChanged(null);
  }

  return (
    <div className="app">
      <h1>Rubik Solver</h1>
      <br />
      <p className="subtitle">Click a sticker to cycle its color</p>

      <div className="cube-wrapper">
        <div className="cube-container">
          <div style={{ marginLeft: "-125px", marginBottom: "5px" }}>
            <Face
              cube={cube}
              start={0}
              onStickerClick={handleStickerClick}
              justChangedIndex={lastChanged}
            />
          </div>

          <div className="middle-row">
            <Face
              cube={cube}
              start={36}
              onStickerClick={handleStickerClick}
              justChangedIndex={lastChanged}
            />
            <Face
              cube={cube}
              start={18}
              onStickerClick={handleStickerClick}
              justChangedIndex={lastChanged}
            />
            <Face
              cube={cube}
              start={9}
              onStickerClick={handleStickerClick}
              justChangedIndex={lastChanged}
            />
            <Face
              cube={cube}
              start={45}
              onStickerClick={handleStickerClick}
              justChangedIndex={lastChanged}
            />
          </div>

          <div style={{ marginLeft: "-125px", marginTop: "5px" }}>
            <Face
              cube={cube}
              start={27}
              onStickerClick={handleStickerClick}
              justChangedIndex={lastChanged}
            />
          </div>
        </div>
      </div>

      <div className="controls">
        <div className="button-row">
          <button disabled={loading} onClick={solveCube}>
            {loading ? "Solving..." : "Solve"}
          </button>
          <button onClick={resetCube}>Reset</button>
        </div>

        <div className="info-panel">
          {colorOrder.map((c) => (
            <div
              key={c}
              className={"info-chip" + (counts[c] === 9 ? " complete" : "")}
            >
              <span className="swatch" style={{ backgroundColor: colors[c] }} />
              {colorLabels[c]}: {counts[c]}/9
            </div>
          ))}
        </div>

        {error && <p className="error-message">{error}</p>}

        <div className="solution-box">
          <h2>Solution</h2>
          <div className="solution-moves">
            {solution.map((move, i) => (
              <span
                key={i}
                className="move-chip"
                style={{ animationDelay: `${i * 0.03}s` }}
              >
                {move}
              </span>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
}

export default App;
