// ============================================================
// DO NOT EDIT. This file is NOT part of your submission and is
// replaced with the original when your work is graded. Changes
// here may cause the autograder to fail!
// ============================================================

/*
 * Copyright 2021 Marc Liberatore.
 */

package graphs;

public interface GraphMarker<V> {
	void clearMarks();

	void mark(V vertex);

	void unmark(V vertex);

	boolean isMarked(V vertex);

	int countMarked();
}
