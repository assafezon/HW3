package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[]{0.0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		int deg = coefficients.length - 1;
		while (deg > 0 && coefficients[deg] == 0) {
			deg--;
		}

		this.coefficients = new double[deg + 1];
		System.arraycopy(coefficients, 0, this.coefficients, 0, deg + 1);
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.coefficients.length - 1;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		return n >= this.coefficients.length ? 0.0 : this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= this.coefficients.length) {
			if (c == 0) {
				return;
			}
			double[] expanded = new double[n + 1];
			System.arraycopy(this.coefficients, 0, expanded, 0, this.coefficients.length);
			expanded[n] = c;
			this.coefficients = expanded;
        	return;
		}

		this.coefficients[n] = c;
		if (n == this.coefficients.length - 1 && c == 0 && n > 0) {
			int deg = n;
			while (deg > 0 && this.coefficients[deg] == 0) {
				deg--;
			}
			double[] trimmed = new double[deg + 1];
			System.arraycopy(this.coefficients, 0, trimmed, 0, deg + 1);
			this.coefficients = trimmed;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxDegree = Math.max(this.getDegree(), polynomial.getDegree());
		double[] sum = new double[maxDegree + 1];
		for (int i = 0; i <= maxDegree; i++) {
			sum[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(sum);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0) {
        	return new Polynomial();
		}
		double[] product = new double[this.coefficients.length];
		for (int i = 0; i < this.coefficients.length; i++) {
			product[i] = this.coefficients[i] * a;
		}
		return new Polynomial(product);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0;
		for (int i = 0; i < this.coefficients.length; i++) {
			sum += this.coefficients[i] * Math.pow(x, i);
		}
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.coefficients.length == 1) {
			return new Polynomial();
		}
		double[] derivative = new double[this.coefficients.length - 1];
		for (int i = 1; i < this.coefficients.length; i++) {
			derivative[i - 1] = this.coefficients[i] * i;
		}
		return new Polynomial(derivative);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first = this.getFirstDerivation();
    	Polynomial second = first.getFirstDerivation();
    	return first.computePolynomial(x) == 0 && second.computePolynomial(x) != 0;
	}
}
