package operators;

public class UnaryOperator {

	public static void main(String[] args) {
		System.out.println("Unary Operatos-https://youtu.be/7nMpCcHH0k8?si=m0QFSh3A9yR47-o0");
		System.out.println("-------------Unary Operatos--Increment (++) and Decrement (- -)-------------");
		System.out.println(" ");
		
		System.out.println("Increment (++)-post increment:later ");
		int i=1;
		int j=i++;//post increment:later
		//j=1 & i=2
		System.out.println(i );
		System.out.println(j  );
		
		System.out.println("Increment (++)-pre increment:before ");
		int l=1;
		int k=++l;//pre increment:before
		System.out.println(l);//  2
		System.out.println(k);// 2

		int o=1;
		int x=o++ + ++o;
		    //1   +   3  
		System.out.println(x );//4
		int y=++o + ++o;
		System.out.println(y );//9
		
		System.out.println(" ------------Example 1---------");

		System.out.println(" i= "+i);
		System.out.println(" j= "+j);
		System.out.println(" l= "+l);
		System.out.println(" k= "+k);
		System.out.println(" x= "+x);
		System.out.println(" y= "+y);


		int z=i+j+l++ +k++ + ++x + ++y;
		     //2+1+2+2+        5 +   10 
		System.out.println(z);//22
		

		System.out.println("Decrement (--)-post increment:later ");
		int a=1;
		int b=i--;//post decrement:later
		
		System.out.println(a );//1
		System.out.println(b  );//2
		
		System.out.println("Decrement (--)-pre increment:before ");
		int p=1;
		int q=--l;//pre decrement:before
		System.out.println(p);//1
		System.out.println(q);//2

		int r=1;
		int s=r-- + --r;
		    //1   +   3  
		System.out.println(s );//0
		int t=--r + --r;
		System.out.println(t );//-5
		
		System.out.println(" ------------Example 2---------");

		System.out.println(" a= "+a);
		System.out.println(" b= "+b);
		System.out.println(" p= "+p);
		System.out.println(" q= "+q);
		System.out.println(" s= "+s);
		System.out.println(" t= "+t);


		int u=a-b-p-- -q-- + --s + --t;
		     //1-2-1  -2 +     -1 +  -6
		System.out.println(u);//-11


	}

}
