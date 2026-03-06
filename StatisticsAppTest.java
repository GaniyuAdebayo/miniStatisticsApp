import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class StatisticsAppTest{

	@Test
	public void testAverageOfScores(){

		double [] scores = {7, 3, 8, 1, 7, 3, 9};

		double expected = StatisticsApp.getScoresAverage(scores);

		double actual = 5.43;

		assertEquals(expected, actual);		

	}

	@Test
	public void testSquareRootIsEqual(){
		double expected = 10.0;
		double actual = StatisticsApp.getSquareRoot(100);

		assertEquals(expected, actual);

	}

	@Test
	public void testVarianceIsEqual(){
		double [] scores = {7, 3, 8, 1, 7, 3, 9};
		double actual = StatisticsApp.getVariance(scores);
		double expected = 7.96;

		assertEquals(expected, actual);

	}

	@Test
	public void testStandardDeviationIsEqual(){
		double [] scores = {7, 3, 8, 1, 7, 3, 9};
		double actual = StatisticsApp.getStandardDeviation(scores);
		double expected = 2.82;

		assertEquals(expected, actual);

	}

}