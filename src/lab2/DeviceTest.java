package lab2;
import java.util.HashSet;
public class DeviceTest {
	public static void main(String[] args) {
		HashSet<Device> devices = new HashSet<>();
		
		Device d1 = new Device("Apple","Macbook");
		Device d2 = new Device("Apple","Macbook");
		
		Smartphone s1 = new Smartphone("Samsung","S24","111");
		Smartphone s2 = new Smartphone("Samsung","S24","111");
		Smartphone s3 = new Smartphone("Samsung","S24","222");
		
		devices.add(d1);
		devices.add(d2);
		devices.add(s1);
		devices.add(s2);
		devices.add(s3);
		
		for(Device d : devices) {
			System.out.println(d);
		}
		
		System.out.println("Size of HashSet = " + devices.size());
	}
}
