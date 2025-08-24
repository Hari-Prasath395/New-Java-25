package day14;


/*In Java, all classes implicitly extend the `Object` class, which provides common methods like 
 * `toString()`, `equals()`, and `hashCode()`. However, Java does not support multiple inheritance
 *  with classes because it can lead to ambiguity when multiple parent classes have methods with the 
 *  same signature. This ambiguity makes it difficult for the compiler to determine which method to 
 *  inherit. Instead, Java allows multiple inheritance through **interfaces**, which do not contain 
 *  method implementations (until Java 8, where default methods were introduced). This avoids conflicts 
 *  and ensures a clear and structured inheritance model.
 * 
 */
class ABC{
	
}

class XYZ{
	
}

public class Test_MultipleIn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

/*In an interview, you can explain the `public static void main(String args[])` method as follows:

1. **Entry Point**:  
   - This method is the entry point of any Java application. The JVM (Java Virtual Machine) starts execution from this method.

2. **Breakdown of Keywords**:  
   - `public`: It allows the method to be accessible from anywhere, ensuring that the JVM can invoke it.  
   - `static`: It enables the JVM to call the method without creating an instance of the class.  
   - `void`: It means the method does not return any value.  
   - `main`: This is the predefined method name that acts as the execution starting point.  
   - `String args[]`: It is an array of `String` type that allows command-line arguments to be passed to the program.

3. **Alternative Syntax**:  
   - `String[] args`, `String... args`, and `String args[]` are valid, but the standard convention is `String[] args`.

4. **Common Mistakes**:  
   - Using lowercase `string` instead of `String` (Java is case-sensitive).  
   - Changing `main` to another name (JVM specifically looks for `main`).  
   - Removing `static`, which would require object creation before calling the method.  

Would you like an example or a deeper explanation of any part?
 * 
 * */
