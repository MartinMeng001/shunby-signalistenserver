package EM;

import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;

public class Matrix {
		private int m, n;
		private double[][] A;
	   /** Construct an m-by-n matrix of zeros. 
	   @param m    Number of rows.
	   @param n    Number of colums.
	   */

	   public Matrix (int m, int n) {
	      this.m = m;
	      this.n = n;
	      A = new double[m][n];
	   }
	   
	   /** Construct a matrix quickly without checking arguments.
	   @param A    Two-dimensional array of doubles.
	   @param m    Number of rows.
	   @param n    Number of colums.
	   */

	   public Matrix (double[][] A, int m, int n) {
	      this.A = A;
	      this.m = m;
	      this.n = n;
	   }
	   
	   /** Access the internal two-dimensional array.
	   @return     Pointer to the two-dimensional array of matrix elements.
	   */

	   public double[][] getArray () {
	      return A;
	   }
	   
	   /** Generate identity matrix
	   @param m    Number of rows.
	   @param n    Number of colums.
	   @return     An m-by-n matrix with ones on the diagonal and zeros elsewhere.
	   */

	   public static Matrix identity (int m, int n) {
	      Matrix A = new Matrix(m,n);
	      double[][] X = A.getArray();
	      for (int i = 0; i < m; i++) {
	         for (int j = 0; j < n; j++) {
	            X[i][j] = (i == j ? 1.0 : 0.0);
	         }
	      }
	      return A;
	   }
	   
	   /** Matrix transpose.
	   @return    A'
	   */

	   public Matrix transpose () {
	      Matrix X = new Matrix(n,m);
	      double[][] C = X.getArray();
	      for (int i = 0; i < m; i++) {
	         for (int j = 0; j < n; j++) {
	            C[j][i] = A[i][j];
	         }
	      }
	      return X;
	   }

	   
		   /** Solve A*X = B
		   @param B    right hand side
		   @return     solution if A is square, least squares solution otherwise
		   */

			public Matrix solve (Matrix B) {
		      return (m == n ? (new LUDecomposition(this)).solve(B) : (new QRDecomposition(this)).solve(B));
		   }
		   /** Matrix inverse or pseudoinverse
		   @return     inverse(A) if A is square, pseudoinverse otherwise.
		   */
			public Matrix inverse () {
			      return solve(identity(m,m));
			  }

		   /** Matrix determinant
		   @return     determinant
		   */

			public double det () {
			      return new LUDecomposition(this).det();
			   }
			
		    /** Copy the internal two-dimensional array.
			   @return     Two-dimensional array copy of matrix elements.
			 */

			public double[][] getArrayCopy () {
			    double[][] C = new double[m][n];
			    for (int i = 0; i < m; i++) {
			       for (int j = 0; j < n; j++) {
			           C[i][j] = A[i][j];
			       }
			    }
			     return C;
			 }
			
			/** Get row dimension.
			 * A = new double[m][n];
			   @return     m, the number of rows.
			*/

		   public int getRowDimension () {
			    return m;
		   }
		   
		   /** Get column dimension.
		    * A = new double[m][n];
		   @return     n, the number of columns.
		   */
		   public int getColumnDimension () {
		      return n;
		   }
		   
		   /** Get a submatrix.
		   @param i0   Initial row index
		   @param i1   Final row index
		   @param j0   Initial column index
		   @param j1   Final column index
		   @return     A(i0:i1,j0:j1)
		   @exception  ArrayIndexOutOfBoundsException Submatrix indices
		   */

		   public Matrix getMatrix (int i0, int i1, int j0, int j1) {
		      Matrix X = new Matrix(i1-i0+1,j1-j0+1);
		      double[][] B = X.getArray();
		      //System.out.println("......It is OK!");
		      try {
		         for (int i = i0; i <= i1; i++) {
		            for (int j = j0; j <= j1; j++) {
		               B[i-i0][j-j0] = A[i][j];
		            }
		         }
		      } catch(ArrayIndexOutOfBoundsException e) {
		         throw new ArrayIndexOutOfBoundsException("Submatrix indices");
		      }
		      //System.out.println("It is OK!");
		      return X;
		   }

		   /** Get a submatrix.
		   @param r    Array of row indices.
		   @param i0   Initial column index
		   @param i1   Final column index
		   @return     A(r(:),j0:j1)
		   @exception  ArrayIndexOutOfBoundsException Submatrix indices
		   */

		   public Matrix getMatrix (int[] r, int j0, int j1) {
		      Matrix X = new Matrix(r.length,j1-j0+1);
		      double[][] B = X.getArray();
		      try {
		         for (int i = 0; i < r.length; i++) {
		            for (int j = j0; j <= j1; j++) {
		               B[i][j-j0] = A[r[i]][j];
		            }
		         }
		      } catch(ArrayIndexOutOfBoundsException e) {
		         throw new ArrayIndexOutOfBoundsException("Submatrix indices");
		      }
		      return X;
		   }
		

		   /** Get a single element.
		   @param i    Row index.
		   @param j    Column index.
		   @return     A(i,j)
		   @exception  ArrayIndexOutOfBoundsException
		   */

		   public double get (int i, int j) {
		      return A[i][j];
		   }
		   
		   /** Set a single element.
		   @param i    Row index.
		   @param j    Column index.
		   @param s    A(i,j).
		   @exception  ArrayIndexOutOfBoundsException
		   */

		   public void set (int i, int j, double s) {
		      A[i][j] = s;
		   }
		   /** add by cc.
		    adjust the matrix is zero.
		   */
		   public boolean zeromatrix () {
			   boolean zeroflag=true;
			   for(int i=0;i<m;i++)
			   {
				   for(int j=0;i<n;j++)
				   {
					   if(A[i][j]!=0)
					   {
						   zeroflag=false;
						   break;
					   }
				   }
			   }
			      return zeroflag;
			   }
		   

		   /** Set a submatrix.
		   @param i0   Initial row index
		   @param i1   Final row index
		   @param j0   Initial column index
		   @param j1   Final column index
		   @param X    A(i0:i1,j0:j1)
		   @exception  ArrayIndexOutOfBoundsException Submatrix indices
		   */

		   public void setMatrix (int i0, int i1, int j0, int j1, Matrix X) {
			  //System.out.println("here!!");
		      try {
		         for (int i = i0; i <= i1; i++) {
		            for (int j = j0; j <= j1; j++) {
		            //   System.out.println("i,j:"+i+";"+j);
		               A[i][j] = X.get(i-i0,j-j0);
		             //  System.out.println("A[i][j]:"+X.get(i-i0,j-j0));
		            }
		         }
		      } catch(ArrayIndexOutOfBoundsException e) {
		         throw new ArrayIndexOutOfBoundsException("Submatrix indices");
		      }
		   }
		   
		   /** A = A + B
		   @param B    another matrix
		   @return     A + B
		   */

		   public Matrix plusEquals (Matrix B) {
			 // System.out.println("plusEquals");
			 // this.print(1, 4);
			 // B.print(1, 4);
		      checkMatrixDimensions(B);
		      for (int i = 0; i < m; i++) {
		         for (int j = 0; j < n; j++) {
		            A[i][j] = A[i][j] + B.A[i][j];
		         }
		      }
		    //  System.out.println("plusEquals !");
		    //  this.print(1, 4);
		      return this;
		   }

		   /** C = A - B
		   @param B    another matrix
		   @return     A - B
		   */

		   public Matrix minus (Matrix B) {
			  //System.out.println(" minus... It is OK!"+m+";"+n+";"+B.getRowDimension()+";"+B.getColumnDimension());
		      checkMatrixDimensions(B);
		      Matrix X = new Matrix(m,n);
		          double[][] C = X.getArray();
		      for (int i = 0; i < m; i++) {
		         for (int j = 0; j < n; j++) {
		            C[i][j] = A[i][j] - B.A[i][j];
		         }
		      }
		      //System.out.println(" minus It is OK!");
		      return X;
		   }
		   /** Element-by-element multiplication, C = A.*B
		   @param B    another matrix
		   @return     A.*B
		   */

		   public Matrix arrayTimes (Matrix B) {
		      checkMatrixDimensions(B);
		      Matrix X = new Matrix(m,n);
		      double[][] C = X.getArray();
		      for (int i = 0; i < m; i++) {
		         for (int j = 0; j < n; j++) {
		            C[i][j] = A[i][j] * B.A[i][j];
		         }
		      }
		      return X;
		   }
		   
		   /** Multiply a matrix by a scalar, C = s*A
		   @param s    scalar
		   @return     s*A
		   */

		   public Matrix times (double s) {
		      Matrix X = new Matrix(m,n);
		      double[][] C = X.getArray();
		     // if(s!=0)
		      {
			       for (int i = 0; i < m; i++) {
			         for (int j = 0; j < n; j++) {
			            C[i][j] = s*A[i][j];
			            }
			      } 
		      }
		     /*  else{
		    	  System.out.println("times, the input munber is zero!");
		    	  for (int i = 0; i < m; i++) {
				         for (int j = 0; j < n; j++) {
				            C[i][j] = Double.MIN_VALUE;
				            }
				      } 
		      }*/
		      //System.out.println("times");
		     // X.print(1, 4);
		      return X;
		   }
		   public Matrix times (int s) {
			      Matrix X = new Matrix(m,n);
			      double[][] C = X.getArray();
			      //System.out.println("times "+"m:"+m+"n:"+n+";"+A.length+";"+A[0].length);
			      for (int i = 0; i < m; i++) {
			         for (int j = 0; j < n; j++) {
			            C[i][j] = A[i][j]/s;
			            //System.out.println("C"+A[i][j]+";"+C[i][j]+";"+s);
			         }
			      } 
			    //System.out.println(" int version times"+s);
			    // X.print(1, 4);
			      return X;
			   }
		   /** Matrix trace.
		   @return     sum of the diagonal elements.
		   */

		   public double trace () {
		      double t = 0;
		      for (int i = 0; i < Math.min(m,n); i++) {
		         t += A[i][i];
		      }
		      return t;
		   }
		   /** Linear algebraic matrix multiplication, A * B
		   @param B    another matrix
		   @return     Matrix product, A * B
		   @exception  IllegalArgumentException Matrix inner dimensions must agree.
		   */

		   public Matrix times (Matrix B) {
			  //System.out.println("times");
		      if (B.m != n) {
		         throw new IllegalArgumentException("Matrix inner dimensions must agree.");
		      }
		      Matrix X = new Matrix(m,B.n);
		      double[][] C = X.getArray();
		      double[] Bcolj = new double[n];
		      for (int j = 0; j < B.n; j++) {
		         for (int k = 0; k < n; k++) {
		            Bcolj[k] = B.A[k][j];
		         }
		         for (int i = 0; i < m; i++) {
		            double[] Arowi = A[i];
		            double s = 0;
		            for (int k = 0; k < n; k++) {
		               s += Arowi[k]*Bcolj[k];
		            }
		            C[i][j] = s;
		         }
		      }
		      //System.out.println("times !");
		      return X;
		   }
		   /** Print the matrix to stdout.   Line the elements up in columns
		     * with a Fortran-like 'Fw.d' style format.
		   @param w    Column width.
		   @param d    Number of digits after the decimal.
		   */

		   public void print (int w, int d) {
		      print(new PrintWriter(System.out,true),w,d); }
		   /** Print the matrix to the output stream.   Line the elements up in
		     * columns with a Fortran-like 'Fw.d' style format.
		   @param output Output stream.
		   @param w      Column width.
		   @param d      Number of digits after the decimal.
		   */

		   public void print (PrintWriter output, int w, int d) {
		      DecimalFormat format = new DecimalFormat();
		      format.setDecimalFormatSymbols(new DecimalFormatSymbols(Locale.US));
		      format.setMinimumIntegerDigits(1);
		      format.setMaximumFractionDigits(d);
		      format.setMinimumFractionDigits(d);
		      format.setGroupingUsed(false);
		      print(output,format,w+2);
		   }
		   /** Print the matrix to the output stream.  Line the elements up in columns.
		     * Use the format object, and right justify within columns of width
		     * characters.
		     * Note that is the matrix is to be read back in, you probably will want
		     * to use a NumberFormat that is set to US Locale.
		   @param output the output stream.
		   @param format A formatting object to format the matrix elements 
		   @param width  Column width.
		   @see java.text.DecimalFormat#setDecimalFormatSymbols
		   */

		   public void print (PrintWriter output, NumberFormat format, int width) {
		      output.println();  // start on new line.
		      for (int i = 0; i < m; i++) {
		         for (int j = 0; j < n; j++) {
		            String s = format.format(A[i][j]); // format the number
		            int padding = Math.max(1,width-s.length()); // At _least_ 1 space
		            for (int k = 0; k < padding; k++)
		               output.print(' ');
		            output.print(s);
		         }
		         output.println();
		      }
		      output.println();   // end with blank line.
		   }
		   /* ------------------------
		   Private Methods
		 * ------------------------ */

		   /** Check if size(A) == size(B) **/

		   private void checkMatrixDimensions (Matrix B) {
		      if (B.m != m || B.n != n) {
		         throw new IllegalArgumentException("Matrix dimensions must agree."+" A.m "+m+" A.n "+n+" B.m "+B.m+" B.n "+B.n);
		      }
		   }

}
