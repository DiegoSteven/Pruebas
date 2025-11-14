package com.origami.report.model;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Properties;

public class FeatureCollectionPoligon implements Serializable {

    private String type;
    private LinkedList<Feature> features;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LinkedList<Feature> getFeatures() {
        return features;
    }

    public void setFeatures(LinkedList<Feature> features) {
        this.features = features;
    }

    public class Feature {

        public String type;
        public Properties properties;
        public Geometry geometry;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Properties getProperties() {
            return properties;
        }

        public void setProperties(Properties properties) {
            this.properties = properties;
        }

        public Geometry getGeometry() {
            return geometry;
        }

        public void setGeometry(Geometry geometry) {
            this.geometry = geometry;
        }

        @Override
        public int hashCode() {
            int hash = 7;
            hash = 59 * hash + Objects.hashCode(this.type);
            hash = 59 * hash + Objects.hashCode(this.geometry);
            return hash;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            if (getClass() != obj.getClass()) {
                return false;
            }
            final Feature other = (Feature) obj;
            if (!Objects.equals(this.type, other.type)) {
                return false;
            }
            return Objects.equals(this.geometry, other.geometry);
        }

    }

    private class Geometry {

        private String type;
        public LinkedList<LinkedList<LinkedList<Double>>> coordinates;
        public LinkedList<Double> pcoordinates;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public LinkedList<LinkedList<LinkedList<Double>>> getCoordinates() {
            return coordinates;
        }

        public void setCoordinates(LinkedList<LinkedList<LinkedList<Double>>> coordinates) {
            this.coordinates = coordinates;
        }

        public LinkedList<Double> getPcoordinates() {
            return pcoordinates;
        }

        public void setPcoordinates(LinkedList<Double> pcoordinates) {
            this.pcoordinates = pcoordinates;
        }

        @Override
        public String toString() {
            return "Geometry{"
                    + "type='" + type + '\''
                    + ", coordinates=" + coordinates
                    + ", pcoordinates=" + pcoordinates
                    + '}';
        }
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 37 * hash + Objects.hashCode(this.type);
        hash = 37 * hash + Objects.hashCode(this.features);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final FeatureCollectionPoligon other = (FeatureCollectionPoligon) obj;
        if (!Objects.equals(this.type, other.type)) {
            return false;
        }
        return Objects.equals(this.features, other.features);
    }

    public String toGeomText() {
        if (this.features == null && type == null) {
            return "'((0 0))'";
        }
        if (this.features == null) {
            return "'" + type.toUpperCase() + "((0 0))'";
        }
        StringBuilder buffer = new StringBuilder("");
        buffer.append("'MULTI").append(features.get(0).getGeometry().getType().toUpperCase());
        buffer.append(" (");
        int countf = 0;
        for (Feature feature : features) {
            int count_ = 0;
            if (countf > 0) {
                buffer.append(",");
            }
            if (feature.getType().equalsIgnoreCase("Point")) {
                buffer.append(" (");
                for (Double c : feature.getGeometry().getPcoordinates()) {
                    if (count_ > 0) {
                        buffer.append(" ");
                    }
                    buffer.append(c);
                    count_++;
                }
                buffer.append(") ");
            } else {
                buffer.append(" ((");
                for (LinkedList<LinkedList<Double>> c : feature.getGeometry().getCoordinates()) {
                    count_ = 0;
                    for (LinkedList p : c) {
                        if (count_ > 0) {
                            buffer.append(", ");
                        }
                        buffer.append(p.get(0)).append(" ").append(p.get(1));
                        count_++;
                    }
                }
                buffer.append("))");
            }
            countf++;
        }
        buffer.append(")'");
        return buffer.toString();
    }

    public String toGeomTextTransform() {
        return "ST_Transform(ST_GeomFromText(" + toGeomText() + ", 4326), 32717)";
    }
}
