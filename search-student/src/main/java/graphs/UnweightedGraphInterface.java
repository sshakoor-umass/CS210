// ============================================================
// DO NOT EDIT. This file is NOT part of your submission and is
// replaced with the original when your work is graded. Changes
// here may cause the autograder to fail!
// ============================================================

/*
 * Copyright 2021 Marc Liberatore.
 */

package graphs;

public interface UnweightedGraphInterface<V> extends GraphInterface<V> {
	void addEdge(V fromVertex, V toVertex);
}
