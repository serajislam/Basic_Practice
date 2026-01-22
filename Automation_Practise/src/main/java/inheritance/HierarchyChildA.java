package inheritance;

public class HierarchyChildA extends HierarchyParent{
	
	int hica = 10;
	int hia1 = 20;
	int addHica = hica + hia1;

	public void additionOfHCA() {
		System.out.println("I am in HierarchyChildA " + addHica);
	}

}
