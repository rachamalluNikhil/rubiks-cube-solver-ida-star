package com.nikhil.rubiksolver.solver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
public class Cube{
    char[] cube = new char[54];
    public Cube(){
        Arrays.fill(cube,0,9,'w');
        Arrays.fill(cube,9,18,'r');
        Arrays.fill(cube,18,27,'g');
        Arrays.fill(cube,27,36,'y');
        Arrays.fill(cube,36,45,'o');
        Arrays.fill(cube,45,54,'b');
    }
    public Cube(char[] state) {
        cube = state.clone();
    }
    public void printCube() {
        System.out.println("        " + cube[0] + " " + cube[1] + " " + cube[2]);
        System.out.println("        " + cube[3] + " " + cube[4] + " " + cube[5]);
        System.out.println("        " + cube[6] + " " + cube[7] + " " + cube[8]);
        System.out.println();
        for (int row = 0; row < 3; row++) {
            int l = 36 + row * 3;
            int f = 18 + row * 3;
            int r = 9 + row * 3;
            int b = 45 + row * 3;
            System.out.print(
                cube[l] + " " + cube[l+1] + " " + cube[l+2] + "   "
            );
            System.out.print(
                cube[f] + " " + cube[f+1] + " " + cube[f+2] + "   "
            );
            System.out.print(
                cube[r] + " " + cube[r+1] + " " + cube[r+2] + "   "
            );
            System.out.print(
                cube[b] + " " + cube[b+1] + " " + cube[b+2]
            );
            System.out.println();
        }
        System.out.println();
        System.out.println("        " + cube[27] + " " + cube[28] + " " + cube[29]);
        System.out.println("        " + cube[30] + " " + cube[31] + " " + cube[32]);
        System.out.println("        " + cube[33] + " " + cube[34] + " " + cube[35]);
    }
    public Cube copy() {
        return new Cube(cube);
    }
    private void rotateFaceClockwise(int start) {

    char[] temp = cube.clone();

    cube[start + 0] = temp[start + 6];
    cube[start + 1] = temp[start + 3];
    cube[start + 2] = temp[start + 0];

    cube[start + 3] = temp[start + 7];
    cube[start + 4] = temp[start + 4];
    cube[start + 5] = temp[start + 1];

    cube[start + 6] = temp[start + 8];
    cube[start + 7] = temp[start + 5];
    cube[start + 8] = temp[start + 2];
}
    private void rotateFaceCounterClockwise(int start) {

    char[] temp = cube.clone();

    cube[start + 0] = temp[start + 2];
    cube[start + 1] = temp[start + 5];
    cube[start + 2] = temp[start + 8];

    cube[start + 3] = temp[start + 1];
    cube[start + 4] = temp[start + 4];
    cube[start + 5] = temp[start + 7];

    cube[start + 6] = temp[start + 0];
    cube[start + 7] = temp[start + 3];
    cube[start + 8] = temp[start + 6];
}

    public void UPrime() {

    char[] temp = cube.clone();

    // Rotate upper face
    rotateFaceClockwise(0);

    // F top row <- L top row
    cube[18] = temp[36];
    cube[19] = temp[37];
    cube[20] = temp[38];

    // R top row <- F top row
    cube[9] = temp[18];
    cube[10] = temp[19];
    cube[11] = temp[20];

    // B top row <- R top row
    cube[45] = temp[9];
    cube[46] = temp[10];
    cube[47] = temp[11];

    // L top row <- B top row
    cube[36] = temp[45];
    cube[37] = temp[46];
    cube[38] = temp[47];
}
    public void U() {

    char[] temp = cube.clone();

    // Rotate upper face counter-clockwise
    rotateFaceCounterClockwise(0);

    // F top row <- R top row
    cube[18] = temp[9];
    cube[19] = temp[10];
    cube[20] = temp[11];

    // R top row <- B top row
    cube[9] = temp[45];
    cube[10] = temp[46];
    cube[11] = temp[47];

    // B top row <- L top row
    cube[45] = temp[36];
    cube[46] = temp[37];
    cube[47] = temp[38];

    // L top row <- F top row
    cube[36] = temp[18];
    cube[37] = temp[19];
    cube[38] = temp[20];
}
    public void R() {

    char[] temp = cube.clone();

    rotateFaceClockwise(9);

    // U right <- F right
    cube[2] = temp[20];
    cube[5] = temp[23];
    cube[8] = temp[26];

    // F right <- D right
    cube[20] = temp[29];
    cube[23] = temp[32];
    cube[26] = temp[35];

    // D right <- B left (reversed)
    cube[29] = temp[51];
    cube[32] = temp[48];
    cube[35] = temp[45];

    // B left <- U right (reversed)
    cube[45] = temp[8];
    cube[48] = temp[5];
    cube[51] = temp[2];
}
    public void RPrime() {

    char[] temp = cube.clone();

    rotateFaceCounterClockwise(9);

    // F right <- U right
    cube[20] = temp[2];
    cube[23] = temp[5];
    cube[26] = temp[8];

    // D right <- F right
    cube[29] = temp[20];
    cube[32] = temp[23];
    cube[35] = temp[26];

    // B left <- D right (reversed)
    cube[45] = temp[35];
    cube[48] = temp[32];
    cube[51] = temp[29];

    // U right <- B left (reversed)
    cube[2] = temp[51];
    cube[5] = temp[48];
    cube[8] = temp[45];
}
    public void DPrime() {

    char[] temp = cube.clone();

    // Rotate D face clockwise
    rotateFaceClockwise(27);

    // F bottom <- R bottom
    cube[24] = temp[15];
    cube[25] = temp[16];
    cube[26] = temp[17];

    // L bottom <- F bottom
    cube[42] = temp[24];
    cube[43] = temp[25];
    cube[44] = temp[26];

    // B bottom <- L bottom
    cube[51] = temp[42];
    cube[52] = temp[43];
    cube[53] = temp[44];

    // R bottom <- B bottom
    cube[15] = temp[51];
    cube[16] = temp[52];
    cube[17] = temp[53];
}
    public void D() {

    char[] temp = cube.clone();

    rotateFaceCounterClockwise(27);

    // F bottom <- L bottom
    cube[24] = temp[42];
    cube[25] = temp[43];
    cube[26] = temp[44];

    // R bottom <- F bottom
    cube[15] = temp[24];
    cube[16] = temp[25];
    cube[17] = temp[26];

    // B bottom <- R bottom
    cube[51] = temp[15];
    cube[52] = temp[16];
    cube[53] = temp[17];

    // L bottom <- B bottom
    cube[42] = temp[51];
    cube[43] = temp[52];
    cube[44] = temp[53];
}
    public void L(){
    char[] temp = cube.clone();
    rotateFaceClockwise(36);
     // U left <- B right (reversed)
    cube[0] = temp[53];
    cube[3] = temp[50];
    cube[6] = temp[47];

    // F left <- U left
    cube[18] = temp[0];
    cube[21] = temp[3];
    cube[24] = temp[6];

    // D left <- F left
    cube[27] = temp[18];
    cube[30] = temp[21];
    cube[33] = temp[24];

    // B right <- D left (reversed)
    cube[47] = temp[33];
    cube[50] = temp[30];
    cube[53] = temp[27];
}
    public void LPrime() {

    char[] temp = cube.clone();

    // Rotate left face counterclockwise
    rotateFaceCounterClockwise(36);

    // U left <- F left
    cube[0] = temp[18];
    cube[3] = temp[21];
    cube[6] = temp[24];

    // F left <- D left
    cube[18] = temp[27];
    cube[21] = temp[30];
    cube[24] = temp[33];

    // D left <- B right (reversed)
    cube[27] = temp[53];
    cube[30] = temp[50];
    cube[33] = temp[47];

    // B right <- U left (reversed)
    cube[47] = temp[6];
    cube[50] = temp[3];
    cube[53] = temp[0];
}
    public void F() {

    char[] temp = cube.clone();

    // Rotate front face clockwise
    rotateFaceClockwise(18);

    // U bottom <- L right (reversed)
    cube[6] = temp[44];
    cube[7] = temp[41];
    cube[8] = temp[38];

    // R left <- U bottom
    cube[9] = temp[6];
    cube[12] = temp[7];
    cube[15] = temp[8];

    // D top <- R left (reversed)
    cube[27] = temp[15];
    cube[28] = temp[12];
    cube[29] = temp[9];

    // L right <- D top
    cube[38] = temp[27];
    cube[41] = temp[28];
    cube[44] = temp[29];
}
    public void FPrime() {

    char[] temp = cube.clone();

    rotateFaceCounterClockwise(18);

    // U bottom <- R left
    cube[6] = temp[9];
    cube[7] = temp[12];
    cube[8] = temp[15];

    // R left <- D top (reversed)
    cube[9] = temp[29];
    cube[12] = temp[28];
    cube[15] = temp[27];

    // D top <- L right
    cube[27] = temp[38];
    cube[28] = temp[41];
    cube[29] = temp[44];

    // L right <- U bottom (reversed)
    cube[38] = temp[8];
    cube[41] = temp[7];
    cube[44] = temp[6];
}
    public void B() {

    char[] temp = cube.clone();

    // Rotate back face clockwise
    rotateFaceClockwise(45);

    // U top <- R right
    cube[0] = temp[11];
    cube[1] = temp[14];
    cube[2] = temp[17];

    // R right <- D bottom (reversed)
    cube[11] = temp[35];
    cube[14] = temp[34];
    cube[17] = temp[33];

    // D bottom <- L left
    cube[33] = temp[36];
    cube[34] = temp[39];
    cube[35] = temp[42];

    // L left <- U top (reversed)
    cube[36] = temp[2];
    cube[39] = temp[1];
    cube[42] = temp[0];
}
    public void BPrime() {

    char[] temp = cube.clone();

    rotateFaceCounterClockwise(45);

    // U top <- L left (reversed)
    cube[0] = temp[42];
    cube[1] = temp[39];
    cube[2] = temp[36];

    // R right <- U top
    cube[11] = temp[0];
    cube[14] = temp[1];
    cube[17] = temp[2];

    // D bottom <- R right (reversed)
    cube[33] = temp[17];
    cube[34] = temp[14];
    cube[35] = temp[11];

    // L left <- D bottom
    cube[36] = temp[33];
    cube[39] = temp[34];
    cube[42] = temp[35];
}
    public void U2() {
        U();
        U();
    } 
    public void D2() {
        D();
        D();
    } 
    public void R2() {
        R();
        R();
    }
    public void L2() {
        L();
        L();
    }
    public void F2() {
        F();
        F();
    }
    public void B2() {
        B();
        B();
    } 
    public void applyMove(String move) {

    switch(move) {

        case "U":
            U();
            break;

        case "U'":
            UPrime();
            break;

        case "R":
            R();
            break;

        case "R'":
            RPrime();
            break;
        case "D":
             D();
             break;

        case "D'":
            DPrime();
            break;
        case "L":
            L();
            break;
        case "L'":
            LPrime();
            break;
        case "F":
            F();
            break;
        case "F'":
            FPrime();
            break;
        case "B":
            B();
            break;
        case "B'":
            BPrime();
            break;
        case "U2":
            U2();
            break;
        case "D2":
            D2();
            break;
        case "R2":
            R2();
            break;
        case "L2":
            L2();
            break;
        case "F2":
            F2();
            break;
        case "B2":
            B2();
            break;
        default:
            System.out.println("Invalid move: " + move);
    }
}
    public void applyAlgorithm(String algo) {

    String[] moves = algo.split(" ");

    for(String move : moves) {
        applyMove(move);
    }
}
    public boolean isSolved() {

    for (int i = 0; i < 54; i += 9) {

        char color = cube[i];

        for (int j = i; j < i + 9; j++) {

            if (cube[j] != color) {
                return false;
            }
        }
    }

    return true;
}
    public String getState() {

        return new String(cube);
    }
    public static final String[] MOVES = {

        "U", "U'","U2",
        "D", "D'","D2",
        "R", "R'","R2",
        "L", "L'","L2",
        "F", "F'","F2",
        "B", "B'","B2"
    };
    public List<Cube> generateNeighbors() {

        List<Cube> neighbors = new ArrayList<>();

        for(String move : MOVES) {

            Cube copy = this.copy();

            copy.applyMove(move);

            neighbors.add(copy);
        }

        return neighbors;
    }
    public String randomScramble(int movesCount) {
        Random rand = new Random();
        StringBuilder scramble = new StringBuilder();   
        String prevMove = "";
        for(int i = 0; i < movesCount; i++) {
            String move;
            do {
                move =
                    MOVES[rand.nextInt(MOVES.length)];
            }
            while(
                prevMove.length() > 0 &&
                prevMove.charAt(0) == move.charAt(0)
            );
            applyMove(move);
            scramble.append(move).append(" ");
            prevMove = move;
        }
        return scramble.toString();
    }
    public int heuristic() {

    int misplaced = 0;

    for(int i = 0; i < 54; i += 9) {

        char center = cube[i + 4];

        for(int j = i; j < i + 9; j++) {

            if(j == i + 4)
                continue;

            if(cube[j] != center)
                misplaced++;
        }
    }

    return misplaced / 8;
}
}