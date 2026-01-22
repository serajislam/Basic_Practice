package inheritance;

public class HierarchyChildB extends HierarchyParent{
	
	int hicb = 50;
	int hib1 = 20;
	int addHicb = hicb + hib1;

	public void additionOfHCB() {
		System.out.println("I am in HierarchyChildB " + addHicb);
	}

}
