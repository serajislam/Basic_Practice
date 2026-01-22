package inheritance;

public class MethodOverriddingMain {

	public static void main(String[] args) {
		
		MethodOverriddingChild moc = new MethodOverriddingChild();
		
		moc.methoverridingExm1();
		moc.methoverridingExm2();
		
		//parent class own method
		moc.parentClassOwnMeth();
		//child class own method
		moc.childClassOwnMeth();
		
		moc.varOverridingAndSuperkeywordUses();
		moc.superKeywordExm();
	}

}
