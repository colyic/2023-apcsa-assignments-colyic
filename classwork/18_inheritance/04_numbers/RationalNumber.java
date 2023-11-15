public class RationalNumber extends RealNumber {
  private int numerator, denominator;

  /**Initialize the RationalNumber with the provided values
  *  When the denominator is negative, negate both numerator and denominator.
  *  This handles all cases including if both are negative.
  *  When the denominator parameter is 0, make the fraction 0/1 regardless of the 
  *  numerator. 
  *  All RationalNumbers must reduce() upon construction.
  *@param nume the numerator
  *@param deno the denominator
  */
  public RationalNumber(int nume, int deno){
    super(0.0);//this value is ignored!

    if (deno < 0) {
      numerator = -1 * nume;
      denominator = -1 * deno;
    } else if (deno == 0) {
      numerator = 0;
      denominator = 1;
    } else {
      numerator = nume;
      denominator = deno;
    }

    this.reduce();
  }
  
  /**
  *@return the numerator
  */
  public int getNumerator(){
    return numerator;
  }
  /**
  *@return the denominator
  */
  public int getDenominator(){
    return denominator;
  }


  //NOTE! For two reasons, the @Override annotation is useful.
  //1. If the annotated method does not actually override anything, the compiler issues a warning.
  //2. It can help to make the source code more readable.
  
  @Override
  public double getValue(){
    return numerator / denominator;
  }

  /**
  *@return a new RationalNumber that has the same numerator
  *and denominator as this RationalNumber but reversed.
  */
  public RationalNumber reciprocal() {
    return new RationalNumber(denominator, numerator);
  }
  
  /**
  *@return true when the RationalNumbers have the same numerators and denominators, false otherwise.
  *note, this is NOT an override. If you use equals on a RealNumber that is the other method.
  */
  public boolean equals(RationalNumber other) {
    if (this.compareTo(other) == 0) {
      return true;
    } else {
      return false;
    }
  }

  /**
  *@return the value expressed as "3/4" or "8/3", however 4/1 should be "4"
  */
  @Override
  public String toString() {
    if (numerator % denominator == 0) {
      return "" + numerator / denominator;
    }
    return numerator + "/" + denominator;
  }

  /**Calculate the GCD of two integers.
  *@param a the first integers
  *@param b the second integer
  *@return the value of the GCD
  */
  public static int gcd(int a, int b) {
    if (a < b) {
      int hold = a;
      a = b;
      b = hold;
    }

    int r = a % b;

    while (r != 0) {
      a = b;
      b = r;

      r = a % b;
    }
    return b;
  }

  /**
  *Divide the numerator and denominator by the GCD
  *This must be used to maintain that all RationalNumbers are
  *reduced upon construction.
  */
  public void reduce() {
    int divisor = gcd(numerator, denominator);

    numerator = numerator / divisor;
    denominator = denominator / divisor;
  }
  
  /******************new math operations Return a new RationalNumber!!!!****************/
  //Note: RealNumber methods are inherited, these are NOT override, they are different methods.
  
  /**
  *@return a new RationalNumber that is the product of this and the other
  */
  public RationalNumber multiply(RationalNumber other) {
    return new RationalNumber(numerator * other.numerator, denominator * other.denominator); 
  }

  /**
  *@return a new RationalNumber that is the this divided by the other
  */
  public RationalNumber divide(RationalNumber other) {
    return this.multiply(other.reciprocal());
  }

  /**
  *@return a new RationalNumber that is the sum of this and the other
  */
  public RationalNumber add(RationalNumber other) {
    numerator = numerator * other.denominator;
    other.numerator = other.numerator * denominator; 
    denominator = denominator * other.denominator;

    return new RationalNumber(numerator + other.numerator, denominator);
  }
  /**
  *@return a new RationalNumber that this minus the other
  */
  public RationalNumber subtract(RationalNumber other) {
    other.numerator *= -1;
    return this.add(other);
  }
}