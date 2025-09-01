package EM;

public class QRDecomposition {
	 /** Array for internal storage of decomposition.
	   @serial internal array storage.
	   */
	   private double[][] QR;

	   /** Row and column dimensions.
	   @serial column dimension.
	   @serial row dimension.
	   */
	   private int m, n;

	   /** Array for internal storage of diagonal of R.
	   @serial diagonal of R.
	   */
	   private double[] Rdiag;
	   

	   /** QR Decomposition, computed by Householder reflections.
	   @param A    Rectangular matrix
	   @return     Structure to access R and the Householder vectors and compute Q.
	   */

	   public QRDecomposition (Matrix A) {
	      // Initialize.
	      QR = A.getArrayCopy();
	      m = A.getRowDimension();
	      n = A.getColumnDimension();
	      Rdiag = new double[n];

	      // Main loop.
	      for (int k = 0; k < n; k++) {
	         // Compute 2-norm of k-th column without under/overflow.
	         double nrm = 0;
	         for (int i = k; i < m; i++) {
	            nrm = hypot(nrm,QR[i][k]);
	         }

	         if (nrm != 0.0) {
	            // Form k-th Householder vector.
	            if (QR[k][k] < 0) {
	               nrm = -nrm;
	            }
	            for (int i = k; i < m; i++) {
	               QR[i][k] /= nrm;
	            }
	            QR[k][k] += 1.0;

	            // Apply transformation to remaining columns.
	            for (int j = k+1; j < n; j++) {
	               double s = 0.0; 
	               for (int i = k; i < m; i++) {
	                  s += QR[i][k]*QR[i][j];
	               }
	               s = -s/QR[k][k];
	               for (int i = k; i < m; i++) {
	                  QR[i][j] += s*QR[i][k];
	               }
	            }
	         }
	         Rdiag[k] = -nrm;
	      }
	   }
	   
	   
	   public Matrix solve (Matrix B) {
		      if (B.getRowDimension() != m) {
		         throw new IllegalArgumentException("Matrix row dimensions must agree.");
		      }
	/*	      if (!this.isFullRank()) {
		         throw new RuntimeException("Matrix is rank deficient.");
		      }*/
		      
		      // Copy right hand side
		      int nx = B.getColumnDimension();
		      double[][] X = B.getArrayCopy();

		      // Compute Y = transpose(Q)*B
		      for (int k = 0; k < n; k++) {
		         for (int j = 0; j < nx; j++) {
		            double s = 0.0; 
		            for (int i = k; i < m; i++) {
		               s += QR[i][k]*X[i][j];
		            }
		            s = -s/QR[k][k];
		            for (int i = k; i < m; i++) {
		               X[i][j] += s*QR[i][k];
		            }
		         }
		      }
		      // Solve R*X = Y;
		      for (int k = n-1; k >= 0; k--) {
		         for (int j = 0; j < nx; j++) {
		            X[k][j] /= Rdiag[k];
		         }
		         for (int i = 0; i < k; i++) {
		            for (int j = 0; j < nx; j++) {
		               X[i][j] -= X[k][j]*QR[i][k];
		            }
		         }
		      }
		      return (new Matrix(X,n,nx).getMatrix(0,n-1,0,nx-1));
		   }
	   
	   
	   /** sqrt(a^2 + b^2) without under/overflow. **/
	   public static double hypot(double a, double b) {
	      double r;
	      if (Math.abs(a) > Math.abs(b)) {
	         r = b/a;
	         r = Math.abs(a)*Math.sqrt(1+r*r);
	      } else if (b != 0) {
	         r = a/b;
	         r = Math.abs(b)*Math.sqrt(1+r*r);
	      } else {
	         r = 0.0;
	      }
	      return r;
	   }
}
