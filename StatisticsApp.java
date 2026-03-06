public class StatisticsApp{

	public static double getScoresAverage(double [] scores){
		
		double sumOfScores = 0;
		for (double score : scores){
			sumOfScores += score;
		}

		double averageScore = sumOfScores / scores.length;

		String stringAverage = String.format("%.2f", averageScore);

		return Double.valueOf(stringAverage);

	}

	public static double getVariance(double [] scores){

		double sumOfSquareOfDifferenceBetweenScoreAndAverage = 0;

		for (double score : scores){
			double difference = (score - getScoresAverage(scores));
			sumOfSquareOfDifferenceBetweenScoreAndAverage += (difference * difference);

		}

		double variance = (double) sumOfSquareOfDifferenceBetweenScoreAndAverage / scores.length;

		String stringVariance = String.format("%.2f", variance);

		return Double.valueOf(stringVariance);

	}

	public static double getSquareRoot(double number){

		double numberSquare = 0.0;
		double count = 0.0;

		while (numberSquare < number){

			numberSquare += (count * count);
			count++;
		}

		if ((count * count) != number){

			int counter = 1;

			while (counter <= 3 && count <= number){
				count = 0.5 * (count + (number / count));
				counter++;
			}

			String stringCount = String.format("%.2f", count);
			return Double.valueOf(stringCount);
		}

		return Double.valueOf(String.format("%.2f", count));
	}

	
	public static double getStandardDeviation(double [] number){
		double value = getVariance(number);

		double standardDeviation = getSquareRoot(value);

		return standardDeviation;

	}


}