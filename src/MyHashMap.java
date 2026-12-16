import java.util.ArrayList;
public class MyHashMap {
	// Fields
	ArrayList<Entry>[] buckets;
	
	// Constructor
	public MyHashMap() {
		buckets = new ArrayList[10];
		for (int i = 0; i < buckets.length; i++) {
			buckets[i] = new ArrayList<Entry>();
		}
	}
	
	// Returns an integer value of the given variable name
	public int Hash(String variableName) {
		int total = 0;
		String temp = variableName.toLowerCase();
		for (int i = 0; i < temp.length(); i++) {
			total += variableName.charAt(i);
		}
		return total % 10;
	}
	
	// Add a variable to the bucket
	public void AddEntry(int bucketIndex, String variableName) {
		Entry e = new Entry(variableName, null);
		for (Entry en: buckets[bucketIndex]) {
			if (en.name.equals(variableName)) throw new RuntimeException("Variable: " + '\"' + variableName + '\"' + " already exists");
		}
		buckets[bucketIndex].add(e);
	}
	
	// Read a variable from the bucket
	public void ReadEntry(int bucketIndex, String variableName) {
		for (Entry e: buckets[bucketIndex]) {
			if (e.name.equals(variableName)) {
				System.out.println(e.value.GetValue());
				return;
			}
		}
		throw new RuntimeException("Can not find variable " + variableName);
	}
	
	// Set a value to a variable
	public void SetEntry(int bucketIndex, String variableName, Token value) {
		for (Entry e: buckets[bucketIndex]) {
			if (e.name.equals(variableName)) {
				e.value = value;
				return;
			}
		}
		throw new RuntimeException("Can not find variable " + variableName);
	}
	
	// Delete a variable from the table (for local variable scoping)
	public void DeleteEntry(int bucketIndex, String variableName) {
		ArrayList<Entry> entries = buckets[bucketIndex];
		for (int i = 0; i < entries.size(); i++) {
			if (entries.get(i).name.equals(variableName)) {
				buckets[bucketIndex].remove(i);
				return;
			}
		}
		throw new RuntimeException("Can not find variable " + variableName);
	}
	
	// Returns a variable (also known as Entry)
	public Entry GetEntry(int bucketIndex, String variableName) {
		for (Entry e: buckets[bucketIndex]) {
			if (e.name.equals(variableName)) {
				return e;
			}
		}
		return null;
	}
}
