package inheritance;

public class HierarchyChildC extends HierarchyParent{
	
	int hicc = 100;
	int hic1 = 200;
	int addHicc = hicc +hic1;
	
	public void additionOfHCC() {
		System.out.println("I am in HierarchyChildC " + addHicc);
	}
	

}
