import java.util.Scanner;
class Playerdetails{
	private String name;
	private String city;
	private int age;
	Playerdetails(String a,String b,int c){
		this.name=a;
		this.city=b;
		this.age=c;
	}	
}
public class QuizApp {

	public static void main(String[] args)throws InterruptedException {
		Scanner sc=new Scanner(System.in);
		int lifeline=2;
		System.out.println("Welcome!");
		Thread.sleep(2000);
		System.out.println("Enter the name:");
		String name=sc.nextLine();
		System.out.println("Enter the city:");
		String city=sc.nextLine();
		System.out.println("Enter the age:");
		int age=sc.nextInt();
		Playerdetails p1=new Playerdetails(name,city,age);
		System.out.println("Hello"+name);
		System.out.println("Are you ready to take up the quiz...(Yes/No)?: ");
		System.out.println("1:yes");
		System.out.println("2:no");
		int ans=sc.nextInt();
		if(ans==1) {
			System.out.println("Let's begin the quiz");
			Thread.sleep(2000);
			System.out.println("Rules to start the quiz");
			Thread.sleep(2000);
			System.out.println("\n 1.Quiz contains 10 questions\n 2.There will be two lifeline\n 3.Each question carry one mark\n 4.if no quiz will be terminated\n");
			Thread.sleep(2000);
			int score=0;
			System.out.println("Who is the inventor of java_________\n 1.James Goslling\n 2.Mantin Richards\n 3.Thampson\n 4.Dennis\n 5.Quit");
			System.out.println("Do you want to use lifeline...(Yes/No)?: ");
			System.out.println("1:yes");
			System.out.println("2:no");
			int hint=sc.nextInt();
			if(hint==1) {
				if(lifeline>0) {
					lifeline--;
					System.out.println("1.50/50");
					System.out.println("2.Ask the audience");
					int hintoption=sc.nextInt();
					switch(hintoption) {
						case 1:
							System.out.println("Enter the option:");
							System.out.println("Eliminating two incorrect options");
							System.out.println("2)Mantin Richards 3)Thampson (eliminated)");
							System.out.println("1)James Goslling 4)Dennis");
							break;
						case 2:
							System.out.println("Ask the audience");
							System.out.println("The audience says the answer is James Goslling");
					}
				}
					else {
						System.out.println("No lifelines available");
					}
				}
			System.out.println("Enter your option:");
			int i1=sc.nextInt();
			if(i1==1) {
				System.out.println("Your answer is correct");
				score++;
				System.out.println("Which of the following is a primitive datatype in java_______\n 1.String\n 2.Integer\n 3.Boolean\n 4.ArrayList\\n 5.Quit");
				System.out.println("Do you want to use lifeline...(Yes/No)?: ");
				System.out.println("1:yes");
				System.out.println("2:no");
				int hint1=sc.nextInt();
				if(hint1==1) {
					if(lifeline>0) {
						lifeline--;
						System.out.println("1.50/50");
						System.out.println("2.Ask the audience");
						int hintoption=sc.nextInt();
						switch(hintoption) {
							case 1:
								System.out.println("Enter the option:");
								System.out.println("Eliminating two incorrect options");
								System.out.println("1)String 2)Integer (eliminated)");
								System.out.println("3)Boolean )ArrayList");
								break;
							case 2:
								System.out.println("Ask the audience");
								System.out.println("The audience says the answer is Boolean");
						}
					}
						else {
							System.out.println("No lifelines available");
						}
					}
				System.out.println("Enter your option:");
				int i2=sc.nextInt();
				if(i2==3) {
					System.out.println("Your answer is correct");
					score++;
					System.out.println("Method Overloading is also known as_______\n 1.Method overriding\n 2.3&4\n 3.Virtual polymorphism\n 4.Compiletime polymorphism\\n 5.Quit");
					System.out.println("Do you want to use lifeline...(Yes/No)?: ");
					System.out.println("1:yes");
					System.out.println("2:no");
					int hint2=sc.nextInt();
					if(hint2==1) {
						if(lifeline>0) {
							lifeline--;
							System.out.println("1.50/50");
							System.out.println("2.Ask the audience");
							int hintoption=sc.nextInt();
							switch(hintoption) {
								case 1:
									System.out.println("Enter the option:");
									System.out.println("1.case");
									System.out.println("Eliminating two incorrect options");
									System.out.println("1)Method ovveriding 3)virtual polymorphism (eliminated)");
									System.out.println("1)compiletime polymorphism 2)3&4");
									break;
								case 2:
									System.out.println("Ask the audience");
									System.out.println("The audience says the answer is 3&4");
							}
						}
							else {
								System.out.println("No lifelines available");
							}
						}
					System.out.println("Enter your option:");
					int i3=sc.nextInt();
					if(i3==2) {
						System.out.println("Your answer is correct");
						score++;
						System.out.println("Which keyword is used in constructors_______\n 1.new\n 2.this \n 3.super\n 4.none of the above\\n 5.Quit");
						System.out.println("Do you want to use lifeline...(Yes/No)?: ");
						System.out.println("1:yes");
						System.out.println("2:no");
						int hint3=sc.nextInt();
						if(hint3==1) {
							if(lifeline>0) {
								lifeline--;
								System.out.println("1.50/50");
								System.out.println("2.Ask the audience");
								int hintoption=sc.nextInt();
								switch(hintoption) {
									case 1:
										System.out.println("Enter the option:");
										System.out.println("1.case");
										System.out.println("Eliminating two incorrect options");
										System.out.println("2)this 4)none of the above (eliminated)");
										System.out.println("3)super 1)new");
										break;
									case 2:
										System.out.println("Ask the audience");
										System.out.println("The audience says the answer is super");
								}
							}
								else {
									System.out.println("No lifelines available");
								}
							}
						System.out.println("Enter your option:");
						int i4=sc.nextInt();
						if(i4==3) {
							System.out.println("Your answer is correct");
							score++;
							System.out.println("Methods of priority queue______\n 1.Addfirst()\n2.AddLast\n3.IndexOf()\n4.Add()\\n 5.Quit");
							System.out.println("Do you want to use lifeline...(Yes/No)?: ");
							System.out.println("1:yes");
							System.out.println("2:no");
							int hint4=sc.nextInt();
							if(hint4==1) {
								if(lifeline>0) {
									lifeline--;
									System.out.println("1.50/50");
									System.out.println("2.Ask the audience");
									int hintoption=sc.nextInt();
									switch(hintoption) {
										case 1:
											System.out.println("Enter the option:");
											System.out.println("1.case");
											System.out.println("Eliminating two incorrect options");
											System.out.println("2)Addlast 3)IndexOf (eliminated)");
											System.out.println("1)Addfirst 4)Add");
											break;
										case 2:
											System.out.println("Ask the audience");
											System.out.println("The audience says the answer is Add");
									}
								}
									else {
										System.out.println("No lifelines available");
									}
								}
							System.out.println("Enter your option:");
							int i5=sc.nextInt();
							if(i5==4) {
								System.out.println("Your answer is correct");
								score++;
								System.out.println("How does hashmap print the values______\n 1.Insertion order\n2.Random order\n3.Asscending order\n4.Descending order");
								System.out.println("Do you want to use lifeline...(Yes/No)?: ");
								System.out.println("1:yes");
								System.out.println("2:no");
								int hint5=sc.nextInt();
								if(hint5==1) {
									if(lifeline>0) {
										lifeline--;
										System.out.println("1.50/50");
										System.out.println("2.Ask the audience");
										int hintoption=sc.nextInt();
										switch(hintoption) {
											case 1:
												System.out.println("Enter the option:");
												System.out.println("1.case");
												System.out.println("Eliminating two incorrect options");
												System.out.println("4)Descending order 3)Asscending order (eliminated)");
												System.out.println("1)Insertion order 2)Random order");
												break;
											case 2:
												System.out.println("Ask the audience");
												System.out.println("The audience says the answer is Random order");
										}
									}
										else {
											System.out.println("No lifelines available");
										}
									}
								System.out.println("Enter your option:");
								int i6=sc.nextInt();
								if(i6==2) {
									System.out.println("Your answer is correct");
									score++;
									System.out.println("What is the size of boolean variable______\n 1.8bit\n2.16bit\n3.32bit\n4.not defined\\n 5.Quit");
									System.out.println("Do you want to use lifeline...(Yes/No)?: ");
									System.out.println("1:yes");
									System.out.println("2:no");
									int hint6=sc.nextInt();
									if(hint6==1) {
										if(lifeline>0) {
											lifeline--;
											System.out.println("1.50/50");
											System.out.println("2.Ask the audience");
											int hintoption=sc.nextInt();
											switch(hintoption) {
												case 1:
													System.out.println("Enter the option:");
													System.out.println("1.case");
													System.out.println("Eliminating two incorrect options");
													System.out.println("4)Not defined 3)32bit (eliminated)");
													System.out.println("1)8bit2)16bit");
													break;
												case 2:
													System.out.println("Ask the audience");
													System.out.println("The audience says the answer is 16bit");
											}
										}
											else {
												System.out.println("No lifelines available");
											}
										}
									System.out.println("Enter your option:");
									int i7=sc.nextInt();
									if(i7==2) {
										System.out.println("Your answer is correct");
										score++;
										System.out.println("Default value of double variable______\n 1.0.0d\n2.0.0f\n3.0\n4.null\\n 5.Quit");
										System.out.println("Do you want to use lifeline...(Yes/No)?: ");
										System.out.println("1:yes");
										System.out.println("2:no");
										int hint7=sc.nextInt();
										if(hint7==1) {
											if(lifeline>0) {
												lifeline--;
												System.out.println("1.50/50");
												System.out.println("2.Ask the audience");
												int hintoption=sc.nextInt();
												switch(hintoption) {
													case 1:
														System.out.println("Enter the option:");
														System.out.println("1.case");
														System.out.println("Eliminating two incorrect options");
														System.out.println("4)null 3)0 (eliminated)");
														System.out.println("2)0.0f 1)0.0d");
														break;
													case 2:
														System.out.println("Ask the audience");
														System.out.println("The audience says the answer is 0.0d");
												}
											}
												else {
													System.out.println("No lifelines available");
												}
											}
										System.out.println("Enter your option:");
										int i8=sc.nextInt();
										if(i8==1) {
											System.out.println("Your answer is correct");
											score++;
											System.out.println("Automatic type conversion is possible in which of the following______\n 1.Byte to int\n2.Int to long\n3.Long to int\n4.Short to int\\n 5.Quit");
											System.out.println("Do you want to use lifeline...(Yes/No)?: ");
											System.out.println("1:yes");
											System.out.println("2:no");
											int hint8=sc.nextInt();
											if(hint8==1) {
												if(lifeline>0) {
													lifeline--;
													System.out.println("1.50/50");
													System.out.println("2.Ask the audience");
													int hintoption=sc.nextInt();
													switch(hintoption) {
														case 1:
															System.out.println("Enter the option:");
															System.out.println("1.case");
															System.out.println("Eliminating two incorrect options");
															System.out.println("4)Short to int 3)Long to int (eliminated)");
															System.out.println("1)Byte to int 2)Int to long");
															break;
														case 2:
															System.out.println("Ask the audience");
															System.out.println("The audience says the answer is Int to long\"");
													}
												}
													else {
														System.out.println("No lifelines available");
													}
												}
											System.out.println("Enter your option:");
											int i9=sc.nextInt();
											if(i9==2) {
												System.out.println("Your answer is correct");
												score++;
												System.out.println("Select the valid statement______\n 1.char[] ch=new char[5]\n2.char[] ch=new char[]3.char() ch=new char\n4.Char ch=new char()\\n 5.Quit");
												System.out.println("Do you want to use lifeline...(Yes/No)?: ");
												System.out.println("1:yes");
												System.out.println("2:no");
												int hint9=sc.nextInt();
												if(hint9==1) {
													if(lifeline>0) {
														lifeline--;
														System.out.println("1.50/50");
														System.out.println("2.Ask the audience");
														int hintoption=sc.nextInt();
														switch(hintoption) {
															case 1:
																System.out.println("Enter the option:");
																System.out.println("1.case");
																System.out.println("Eliminating two incorrect options");
																System.out.println("2)char[] ch=new char[] 3)char() ch=new char (eliminated)");
																System.out.println("1)char[] ch=new char[5] 4)Char ch=new char()");
																break;
															case 2:
																System.out.println("Ask the audience");
																System.out.println("The audience says the answer is Char ch=new char()");
														}
													}
														else {
															System.out.println("No lifelines available");
														}
													}
												System.out.println("Enter your option:");
												int i10=sc.nextInt();
												if(i10==4) {
													System.out.println("Your answer is correct");
													score++;
												}else {
													System.out.println("Your answer is incorrect");
													System.out.println("Your score is:"+score);
													
												}
											}else {
												System.out.println("Your answer is incorrect");
												System.out.println("Your score is:"+score);
												
											}
										}else {
											System.out.println("Your answer is incorrect");
											System.out.println("Your score is:"+score);
											
										}
									}else {
										System.out.println("Your answer is incorrect");
										System.out.println("Your score is:"+score);
										
									}	
								}else {
									System.out.println("Your answer is incorrect");
									System.out.println("Your score is:"+score);
									
								}
							}else {
								System.out.println("Your answer is incorrect");
								System.out.println("Your score is:"+score);
								
							}
						}else {
							System.out.println("Your answer is incorrect");
							System.out.println("Your score is:"+score);
							
						}
					}else {
						System.out.println("Your answer is incorrect");
						System.out.println("Your score is:"+score);
						
					}
				}else {
					System.out.println("Your answer is incorrect");
					System.out.println("Your score is:"+score);
					
				}
			}
			else {
				System.out.println("Your answer is incorrect");
				System.out.println("Your score is:"+score);
				
			}
		}
		
		else {
			System.out.println("Quiz Terminated");
		}
		
		
	}

}
