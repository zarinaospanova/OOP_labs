package lab2;
import java.util.Objects;
public class Smartphone extends Device{
	private String imei;
	
	public Smartphone(String brand,String model,String imei) {
		super(brand,model);
		this.imei = imei;
	}
	
	public String getImei() {
		return imei;
	}
	
	public void setImei(String imei) {
		this.imei = imei;
	}
	
	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
		if(o == null || getClass() != o.getClass()) return false;
		if(!super.equals(o)) return false;
		Smartphone that = (Smartphone) o;
		return Objects.equals(imei, that.imei);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(super.hashCode(),imei);
	}
	
	@Override
	public String toString() {
		return "Smartphone{" +
				"brand'" + getBrand() + '\'' +
				", model = '" + getModel() + '\'' +
				", imei = '" + imei + '\'' +
				'}';
	}
}
