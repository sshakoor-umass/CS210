/*
 * Copyright 2023 Marc Liberatore.
 */

package puzzle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import search.SearchProblem;
import search.Searcher;

/**
 * A class to represent an instance of the eight-puzzle.
 * 
 * The spaces in an 8-puzzle are indexed as follows:
 * 
 * 0 | 1 | 2
 * --+---+---
 * 3 | 4 | 5
 * --+---+---
 * 6 | 7 | 8
 * 
 * The puzzle contains the eight numbers 1-8, and an empty space.
 * If we represent the empty space as 0, then the puzzle is solved
 * when the values in the puzzle are as follows:
 * 
 * 1 | 2 | 3
 * --+---+---
 * 4 | 5 | 6
 * --+---+---
 * 7 | 8 | 0
 * 
 * That is, when the space at index 0 contains value 1, the space 
 * at index 1 contains value 2, and so on.
 * 
 * From any given state, you can swap the empty space with a space 
 * adjacent to it (that is, above, below, left, or right of it,
 * without wrapping around).
 * 
 * For example, if the empty space is at index 2, you may swap
 * it with the value at index 1 or 5, but not any other index.
 * 
 * Only half of all possible puzzle states are solvable! See:
 * https://en.wikipedia.org/wiki/15_puzzle
 * for details.
 * 

 * @author liberato
 *
 */
public class EightPuzzle implements SearchProblem<List<Integer>> {

	/**
	 * The solved configuration: values 1-8 in order, with the empty
	 * space (0) in the last position.
	 */
	private static final List<Integer> GOAL =
			Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 0);

	/** The starting configuration of this puzzle instance. */
	private final List<Integer> startingValues;

	/**
	 * Creates a new instance of the 8 puzzle with the given starting values.
	 * 
	 * The values are indexed as described above, and should contain exactly the
	 * nine integers from 0 to 8.
	 * 
	 * @param startingValues
	 *            the starting values, 0 -- 8
	 * @throws IllegalArgumentException
	 *             if startingValues is invalid
	 */
	public EightPuzzle(List<Integer> startingValues) {
		// must be non-null and have exactly nine entries
		if (startingValues == null || startingValues.size() != 9) {
			throw new IllegalArgumentException("Invalid starting values");
		}

		// each value must be a non-null integer in 0..8, with no repeats;
		// together with the size check, this means every value 0-8 appears
		// exactly once
		boolean[] seen = new boolean[9];
		for (Integer value : startingValues) {
			if (value == null || value < 0 || value > 8 || seen[value]) {
				throw new IllegalArgumentException("Invalid starting values");
			}
			seen[value] = true;
		}

		// defensive copy so later changes to the caller's list
		// don't affect this puzzle
		this.startingValues = new ArrayList<>(startingValues);
	}

	/**
	 * Returns the initial state of the puzzle, as supplied to the constructor.
	 * 
	 * @return the starting configuration
	 */
	@Override
	public List<Integer> getInitialState() {
		return startingValues;
	}

	/**
	 * Returns all states reachable from the given state in one move, that is,
	 * by swapping the empty space (0) with an orthogonally adjacent tile.
	 * 
	 * The given state is never modified; each successor is a new list.
	 * 
	 * @param currentState
	 *            the state to generate successors for
	 * @return a list of between two and four successor states
	 */
	@Override
	public List<List<Integer>> getSuccessors(List<Integer> currentState) {
		List<List<Integer>> successors = new ArrayList<>();

		// locate the empty space and convert its index to a row and column
		int blank = currentState.indexOf(0);
		int row = blank / 3;
		int col = blank % 3;

		// {row delta, col delta}: up, down, left, right
		int[][] moves = { {-1, 0}, {1, 0}, {0, -1}, {0, 1} };

		for (int[] move : moves) {
			int newRow = row + move[0];
			int newCol = col + move[1];

			// skip moves that would fall off the board (no wrapping)
			if (newRow < 0 || newRow > 2 || newCol < 0 || newCol > 2) {
				continue;
			}
			int target = newRow * 3 + newCol;

			// copy the state, then swap the blank with the neighboring tile
			List<Integer> next = new ArrayList<>(currentState);
			next.set(blank, currentState.get(target));
			next.set(target, 0);
			successors.add(next);
		}
		return successors;
	}

	/**
	 * Returns true if the given state is the solved configuration.
	 * 
	 * @param state
	 *            the state to test
	 * @return true if state is 1, 2, 3, 4, 5, 6, 7, 8, 0 in order
	 */
	@Override
	public boolean isGoal(List<Integer> state) {
		// GOAL on the left so a null state returns false instead of throwing
		return GOAL.equals(state);
	}

	public static void main(String[] args) {
		EightPuzzle eightPuzzle = new EightPuzzle(Arrays.asList(new Integer[] {1, 2, 3, 4, 0, 6, 7, 5, 8 }));

		List<List<Integer>> solution = new Searcher<List<Integer>>(eightPuzzle).findSolution();
		for (List<Integer> state : solution) {
			System.out.println(state);
		}
		System.out.println(solution.size() + " states in solution");
	}
}