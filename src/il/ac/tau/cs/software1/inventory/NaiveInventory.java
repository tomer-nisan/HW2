package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] stored;
	private int cnt;

	public NaiveInventory() {
		stored = new Collectible[INITIAL_CAPACITY];
		cnt = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (cnt == stored.length) {
			Collectible[] newStored = new Collectible[stored.length * 2];
			for (int i = 0; i < cnt; i++) {
				newStored[i] = stored[i];
			}
			stored = newStored;
		}
		stored[cnt] = collectible;
		cnt++;
	}

	@Override
	public float getTotalWeight() {
		float weight = 0;
		for (int i = 0; i < cnt; i++) {
			float currWeight = stored[i].getWeight();
			weight += currWeight;
		}
		return weight;
	}

	@Override
	public int getCurrentCount() {
		return cnt;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return stored;
	}
}
