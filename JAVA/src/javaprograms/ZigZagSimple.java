package javaprograms;

public class ZigZagSimple {
public static void main(String[] args) {
	int[]a= {1,2,4};
	int[]b= {4,5,6,7};
	int[]c=new int[a.length+b.length];
	int i=0;
	int j=0;
	while(i<a.length && i<b.length) {
		c[j]=a[i];
		j++;
		c[j]=b[i];
		i++;
		j++;
	}
	while(i<a.length) {
		c[j]=a[i];
		i++;
		j++;
	}
	while(i<b.length) {
		c[j]=b[i];
		i++;
		j++;
	}
	for (int j2 = 0; j2 < c.length; j2++) {
		System.out.println(c[j2]);
	}
}
}
