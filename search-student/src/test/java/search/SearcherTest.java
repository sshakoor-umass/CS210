/*
 * Copyright 2026 Marc Liberatore.
 */

package search;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import mazes.Cell;
import mazes.Maze;
import mazes.MazeGenerator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;


// @Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
public class SearcherTest {

	private Maze maze;

	@BeforeEach
	public void before() {
		maze = new MazeGenerator(3, 3, 2).generateDfs();
		/* maze should now be:
		#0#1#2#
		0  S  0
		# # # #
		1     1
		# ### #
		2  G  2
		#0#1#2#
		*/
	}
	
	@Test
	public void testIsValidSolution() {
		List<Cell> solution = new ArrayList<Cell>();
		final Searcher<Cell> s = new Searcher<Cell>(maze);
		solution.add(new Cell(1, 0));
		solution.add(new Cell(0, 0));
		solution.add(new Cell(0, 1));
		solution.add(new Cell(0, 2));
		solution.add(new Cell(1, 2));
		assertTrue(s.isValidSolution(solution));
	}

	@Test
	public void testSolutionStartsNotAtInitialState() {
		List<Cell> solution = new ArrayList<Cell>();
		final Searcher<Cell> s = new Searcher<Cell>(maze);
		solution.add(new Cell(0, 0));
		solution.add(new Cell(0, 1));
		solution.add(new Cell(0, 2));
		solution.add(new Cell(1, 2));
		assertFalse(s.isValidSolution(solution));
	}

	@Test
	public void testSolutionDoesNotReachGoal() {
		List<Cell> solution = new ArrayList<Cell>();
		final Searcher<Cell> s = new Searcher<Cell>(maze);
		solution.add(new Cell(1, 0));
		solution.add(new Cell(0, 0));
		solution.add(new Cell(0, 1));
		solution.add(new Cell(0, 2));
		assertFalse(s.isValidSolution(solution));
	}

	@Test
	public void testSolutionSkipsState() {
		List<Cell> solution = new ArrayList<Cell>();
		final Searcher<Cell> s = new Searcher<Cell>(maze);
		solution.add(new Cell(1, 0));
		solution.add(new Cell(0, 0));
		solution.add(new Cell(0, 2));
		solution.add(new Cell(1, 2));
		assertFalse(s.isValidSolution(solution));
	}

	@Test
	public void testSolutionNotAdjancentStates() {
		List<Cell> solution = new ArrayList<Cell>();
		final Searcher<Cell> s = new Searcher<Cell>(maze);
		solution.add(new Cell(1, 0));
		solution.add(new Cell(1, 1));
		solution.add(new Cell(1, 2));
		assertFalse(s.isValidSolution(solution));
	}
	
	@Test
	public void testSolver() {
		final Searcher<Cell> s = new Searcher<Cell>(maze);
		assertTrue(s.isValidSolution(s.findSolution()));
	}

	@Test
	public void testSolverNoSolution() {
		SearchProblem<Integer> noSolution = new SearchProblem<Integer>() {
			public Integer getInitialState() { return 0; }
			public List<Integer> getSuccessors(Integer st) {
				if (st.equals(0)) {
					List<Integer> result = new ArrayList<Integer>();
					result.add(1);
					result.add(2);
					return result;
				}
				return new ArrayList<Integer>();
			}
			public boolean isGoal(Integer st) { return false; }
		};
		Searcher<Integer> s = new Searcher<Integer>(noSolution);
		List<Integer> solution = s.findSolution();
		assertNotNull(solution);
		assertTrue(solution.isEmpty());
	}

	@Test
	public void testSolverAlreadySolved() {
		SearchProblem<Integer> trivial = new SearchProblem<Integer>() {
			public Integer getInitialState() { return 0; }
			public List<Integer> getSuccessors(Integer st) { return new ArrayList<Integer>(); }
			public boolean isGoal(Integer st) { return st.equals(0); }
		};
		Searcher<Integer> s = new Searcher<Integer>(trivial);
		List<Integer> solution = s.findSolution();
		assertTrue(s.isValidSolution(solution));
		assertEquals(1, solution.size());
	}
}
