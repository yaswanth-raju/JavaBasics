package java8;/*package whatever //do not write package name here */

class CompletableFuture {
	public static void main(String[] args) throws Exception
	{
		java.util.concurrent.CompletableFuture<String> helloFuture
				= java.util.concurrent.CompletableFuture.supplyAsync(() -> "Hello");
		java.util.concurrent.CompletableFuture<String> greetingFuture
				= java.util.concurrent.CompletableFuture.supplyAsync(() -> "World");

		java.util.concurrent.CompletableFuture<String> combinedFuture
				= helloFuture.thenCombine(
				greetingFuture, (m2, m1) -> m1 + " " + m2);

		System.out.println(combinedFuture.get());
	}
}
