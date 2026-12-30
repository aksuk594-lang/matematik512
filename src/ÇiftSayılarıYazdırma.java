
public class ÇiftSayılarıYazdırma {
	static void ciftleriYazdır() {
		int adet = 0;
		for(int i = 1;i<=20;i++) {
			if(i%2==0) {
				System.out.print(i + " ");
				adet++;
			}
		}
		System.out.println();
		System.out.println("adet="+ adet);
	}

	public static void main(String[] args) {
		ciftleriYazdır();
		

	}

}

