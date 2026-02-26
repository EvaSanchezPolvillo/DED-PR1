package edu.uoc.ds.adt;

import edu.uoc.ds.adt.util.Point;

public class SpiralGenerator {

    /**
     * Generates the N first points of an Archimedean spiral.
     * The spiral is defined by the polar equation: r = a + b * theta
     * Cartesian coordinates: x = r * cos(theta), y = r * sin(theta)
     *
     * @param a     initial radius offset
     * @param b     distance between successive turnings
     * @param thetaMax maximum angle (in radians)
     * @param step  angular increment between points
     * @return array of Points on the spiral
     */
    public static Point[] generate(double a, double b, double thetaMax, double step) {
        int n = (int) (thetaMax / step) + 1;
        Point[] points = new Point[n];

        for (int i = 0; i < n; i++) {
            double theta = i * step;
            double r = a + b * theta;
            double x = r * Math.cos(theta);
            double y = r * Math.sin(theta);
            points[i] = new Point(x, y);
        }

        return points;
    }
}
