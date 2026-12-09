/*
 * Copyright 2023 Marc Liberatore.
 */

package search;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;

/**
 * An implementation of a Searcher that performs an iterative search,
 * storing the list of next states in a Queue. This results in a
 * breadth-first search.
 * 
 * @author liberato
 *
 * @param <T> the type for each vertex in the search graph
 */
public class Searcher<T> {
	private final SearchProblem<T> searchProblem;
	
	/**
	 * Instantiates a searcher.
	 * 
	 * @param searchProblem
	 *            the search problem for which this searcher will find and
	 *            validate solutions
	 */
	public Searcher(SearchProblem<T> searchProblem) {
		this.searchProblem = searchProblem;
	}

	/**
	 * Finds and return a solution to the problem, consisting of a list of
	 * states.
	 * 
	 * The list should start with the initial state of the underlying problem.
	 * Then, it should have one or more additional states. Each state should be
	 * a successor of its predecessor. The last state should be a goal state of
	 * the underlying problem.
	 * 
	 * If there is no solution, then this method should return an empty list.
	 * 
	 * @return a solution to the problem (or an empty list)
	 */
	public List<T> findSolution() {
		T initial = searchProblem.getInitialState();

		// Maps each discovered state to the state we reached it from.
		// Its key set doubles as the visited set, so no state is queued twice.
		// The initial state maps to null because it has no predecessor
		// (HashMap permits null values, so we use containsKey to test visits).
		Map<T, T> predecessors = new HashMap<>();
		predecessors.put(initial, null);

		// FIFO queue of states waiting to be expanded; FIFO order is what
		// makes this a breadth-first search (and so finds a shortest solution)
		Queue<T> frontier = new ArrayDeque<>();
		frontier.add(initial);

		while (!frontier.isEmpty()) {
			T current = frontier.remove();

			// reached a goal: walk the predecessor chain back to the start
			if (searchProblem.isGoal(current)) {
				return buildPath(predecessors, current);
			}

			// enqueue every successor we haven't seen before
			for (T next : searchProblem.getSuccessors(current)) {
				if (!predecessors.containsKey(next)) {
					predecessors.put(next, current);
					frontier.add(next);
				}
			}
		}

		// frontier exhausted without finding a goal: no solution exists
		return new ArrayList<>();
	}

	/**
	 * Reconstructs the path from the initial state to the given goal state by
	 * following predecessor links backwards, then reversing the result.
	 * 
	 * @param predecessors
	 *            maps each visited state to the state it was reached from
	 *            (the initial state maps to null)
	 * @param goal
	 *            the goal state at which the search ended
	 * @return the states from the initial state through the goal, in order
	 */
	private List<T> buildPath(Map<T, T> predecessors, T goal) {
		List<T> path = new ArrayList<>();
		for (T state = goal; state != null; state = predecessors.get(state)) {
			path.add(state);
		}
		Collections.reverse(path);
		return path;
	}

	/**
	 * Checks that a solution is valid.
	 * 
	 * THIS METHOD DOES NOT PERFORM SEARCH! It only checks if a provided solution
	 * is valid!
	 * 
	 * A valid solution consists of a list of states. The list should start with
	 * the initial state of the underlying problem. Then, it should have one or
	 * more additional states. Each state should be a successor of its
	 * predecessor. The last state should be a goal state of the underlying
	 * problem.
	 * 
	 * @param solution
	 * @return true iff this solution is a valid solution
	 * @throws NullPointerException
	 *             if solution is null
	 */
	public final boolean isValidSolution(List<T> solution) {
		// the documented behavior is to throw if solution is null
		Objects.requireNonNull(solution);

		// an empty list can't contain even the initial state
		if (solution.isEmpty()) {
			return false;
		}

		// must begin at the problem's initial state
		if (!solution.get(0).equals(searchProblem.getInitialState())) {
			return false;
		}

		// each state must be a legal successor of the one before it
		for (int i = 1; i < solution.size(); i++) {
			T previous = solution.get(i - 1);
			T current = solution.get(i);
			if (!searchProblem.getSuccessors(previous).contains(current)) {
				return false;
			}
		}

		// must end at a goal state
		return searchProblem.isGoal(solution.get(solution.size() - 1));
	}
}