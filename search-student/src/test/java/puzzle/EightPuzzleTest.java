/*
 * Copyright 2026 Marc Liberatore.
 */

package puzzle;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import java.util.concurrent.TimeUnit;


import search.SearchProblem;

// @Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
public class EightPuzzleTest {

	private SearchProblem<List<Integer>> solvedPuzzle;
	private SearchProblem<List<Integer>> oneStepPuzzle;
	private final List<Integer> solved = Arrays.asList(new Integer[] {1, 2, 3, 4, 5, 6, 7, 8, 0});
	private final List<Integer> oneStep = Arrays.asList(new Integer[] {1, 2, 3, 4, 5, 0, 7, 8, 6});

	@BeforeEach
	public void before() {
		solvedPuzzle = new EightPuzzle(solved);
		oneStepPuzzle = new EightPuzzle(oneStep);
	}

	@Test
	public void testInitialState() {
		assertEquals(solved, solvedPuzzle.getInitialState());
		assertEquals(oneStep, oneStepPuzzle.getInitialState());
	}

	@Test
	public void testIsGoalState() {
		assertTrue(solvedPuzzle.isGoal(solved));
		assertTrue(oneStepPuzzle.isGoal(solved));
	}

	@Test
	public void testIsNotGoalState() {
		assertFalse(solvedPuzzle.isGoal(oneStep));
		assertFalse(oneStepPuzzle.isGoal(oneStep));
	}

	@Test
	public void testSuccessors() {
		List<List<Integer>> successors = oneStepPuzzle.getSuccessors(oneStep);
		assertEquals(3, successors.size());
		assertTrue(successors.contains(solved));
		assertTrue(successors.contains(Arrays.asList(new Integer[] {1, 2, 0, 4, 5, 3, 7, 8, 6})));
		assertTrue(successors.contains(Arrays.asList(new Integer[] {1, 2, 3, 4, 0, 5, 7, 8, 6})));
	}

	@Test
	public void testSuccessorsReturnIndependentLists() {
		List<Integer> state = Arrays.asList(new Integer[] { 1, 2, 3, 4, 0, 5, 7, 8, 6 });
		SearchProblem<List<Integer>> p = new EightPuzzle(state);
		List<List<Integer>> s1 = p.getSuccessors(state);
		List<List<Integer>> s2 = p.getSuccessors(state);
		assertNotSame(s1, s2);
		for (int i = 0; i < s1.size(); i++) {
			assertNotSame(s1.get(i), s2.get(i));
		}
	}
}
