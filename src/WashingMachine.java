public class WashingMachine  extends  ElectronicsProduct{
    int warrantyPeriod;

    public WashingMachine(int productId, String name, double price,int warrantyPeriod) {
        super(productId, name, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    void extendWarrantyPeriod(int extraVarrantyPeriod) {
        if(extraVarrantyPeriod > 0){
            warrantyPeriod += extraVarrantyPeriod;
            System.out.println("New warranty period:  " + warrantyPeriod);
        }
        else {
            System.out.println("Invalid warranty period");
        }
    }

}
