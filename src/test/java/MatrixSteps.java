
import com.example.exception.NoSquareException;
import com.example.model.Matrix;
import com.example.service.MatrixMathematics;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class MatrixSteps {

    double det;
    Matrix transposeMatrix;
    Matrix cofactorMatrix;
    Matrix inverseMatrix;
    Matrix mat;

    @Given("I have A Matrix")
    public void iHaveAMatrix() {
        mat = new Matrix();
    }

    // ---------------- DETERMINANT ----------------

    @When("I compute determinant of")
    public void iComputeDeterminantOf(DataTable table)
            throws NoSquareException {

        double[][] data = new double[3][3];

        List<Map<String, Double>> rows =
                table.asMaps(String.class, Double.class);

        for (int i = 0; i < rows.size(); i++) {
            Map<String, Double> columns = rows.get(i);

            data[i][0] = columns.get("col1");
            data[i][1] = columns.get("col2");
            data[i][2] = columns.get("col3");
        }

        mat.setData(data);
        det = MatrixMathematics.determinant(mat);
    }

    @Then("The result of determinant is {double}")
    public void iFindAsDeterminantResult(double expected) {
        assertEquals(expected, det, 0.000001);
    }

    // ---------------- TRANSPOSE ----------------

    @When("I compute transpose of")
    public void iComputeTransposeOf(DataTable table) {

        double[][] data = new double[3][2];

        List<Map<String, Double>> rows =
                table.asMaps(String.class, Double.class);

        for (int i = 0; i < rows.size(); i++) {
            Map<String, Double> columns = rows.get(i);

            data[i][0] = columns.get("col1");
            data[i][1] = columns.get("col2");
        }

        mat.setData(data);
        transposeMatrix = MatrixMathematics.transpose(mat);
    }

    @Then("The result of transpose is")
    public void iFindAsTransposeResult(DataTable table) {

        double[][] data = new double[2][3];

        List<Map<String, Double>> rows =
                table.asMaps(String.class, Double.class);

        for (int i = 0; i < rows.size(); i++) {
            Map<String, Double> columns = rows.get(i);

            data[i][0] = columns.get("col1");
            data[i][1] = columns.get("col2");
            data[i][2] = columns.get("col3");
        }

        Matrix result = new Matrix();
        result.setData(data);

        assertMatrixEquals(result, transposeMatrix);
    }

    // ---------------- COFACTOR ----------------

    @When("I compute cofactor of")
    public void iComputeCofactorOf(DataTable table)
            throws NoSquareException {

        double[][] data = new double[2][2];

        List<Map<String, Double>> rows =
                table.asMaps(String.class, Double.class);

        for (int i = 0; i < rows.size(); i++) {
            Map<String, Double> columns = rows.get(i);

            data[i][0] = columns.get("col1");
            data[i][1] = columns.get("col2");
        }

        mat.setData(data);
        cofactorMatrix = MatrixMathematics.cofactor(mat);
    }

    @Then("The result of cofactor is")
    public void iFindAsCofactorResult(DataTable table) {

        double[][] data = new double[2][2];

        List<Map<String, Double>> rows =
                table.asMaps(String.class, Double.class);

        for (int i = 0; i < rows.size(); i++) {
            Map<String, Double> columns = rows.get(i);

            data[i][0] = columns.get("col1");
            data[i][1] = columns.get("col2");
        }

        Matrix result = new Matrix();
        result.setData(data);

        assertMatrixEquals(result, cofactorMatrix);
    }

    // ---------------- INVERSE ----------------

    @When("I compute inverse of")
    public void iComputeInverseOf(DataTable table)
            throws NoSquareException {

        double[][] data = new double[2][2];

        List<Map<String, Double>> rows =
                table.asMaps(String.class, Double.class);

        for (int i = 0; i < rows.size(); i++) {
            Map<String, Double> columns = rows.get(i);

            data[i][0] = columns.get("col1");
            data[i][1] = columns.get("col2");
        }

        mat.setData(data);
        inverseMatrix = MatrixMathematics.inverse(mat);
    }

    @Then("The result of inverse is")
    public void iFindAsInverseResult(DataTable table) {

        double[][] data = new double[2][2];

        List<Map<String, Double>> rows =
                table.asMaps(String.class, Double.class);

        for (int i = 0; i < rows.size(); i++) {
            Map<String, Double> columns = rows.get(i);

            data[i][0] = columns.get("col1");
            data[i][1] = columns.get("col2");
        }

        Matrix result = new Matrix();
        result.setData(data);

        assertMatrixEquals(result, inverseMatrix);
    }

    // ---------------- MATRIX COMPARISON ----------------

    private void assertMatrixEquals(Matrix expected, Matrix actual) {

        assertEquals(expected.getNrows(), actual.getNrows());
        assertEquals(expected.getNcols(), actual.getNcols());

        for (int i = 0; i < expected.getNrows(); i++) {
            for (int j = 0; j < expected.getNcols(); j++) {

                assertEquals(
                        expected.getValueAt(i, j),
                        actual.getValueAt(i, j),
                        0.000001
                );
            }
        }
    }
}
