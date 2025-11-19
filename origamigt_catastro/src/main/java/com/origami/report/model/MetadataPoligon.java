package com.origami.report.model;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.Objects;

public class MetadataPoligon implements Serializable {
    private String type;
    private Object properties;
    private Geometry geometry;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Object getProperties() {
        return properties;
    }

    public void setProperties(Object properties) {
        this.properties = properties;
    }

    public Geometry getGeometry() {
        return geometry;
    }

    public void setGeometry(Geometry geometry) {
        this.geometry = geometry;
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
            return "Geometry{" +
                    "type='" + type + '\'' +
                    ", coordinates=" + coordinates +
                    ", pcoordinates=" + pcoordinates +
                    '}';
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MetadataPoligon that = (MetadataPoligon) o;
        return Objects.equals(type, that.type) && Objects.equals(properties, that.properties) && Objects.equals(geometry, that.geometry);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, properties, geometry);
    }

    @Override
    public String toString() {
        return "MetadataPoligon{" +
                "type='" + type + '\'' +
                ", properties=" + properties +
                ", geometry=" + geometry +
                '}';
    }

    public String toGeomText() {
        if (this.geometry == null && type == null) {
            return "'((0 0))'";
        }
        if (this.geometry == null) {
            return "'" + type.toUpperCase() + "((0 0))'";
        }
        StringBuilder buffer = new StringBuilder("");
        buffer.append("'").append(getGeometry().getType().toUpperCase());
        int count_ = 0;
        if (this.getGeometry().getType().equalsIgnoreCase("Point")) {
            buffer.append("(");
            for (Double c : geometry.pcoordinates) {
                if (count_ > 0) {
                    buffer.append(" ");
                }
                buffer.append(c);
                count_++;
            }
            buffer.append(")'");
        } else {
            buffer.append("((");
            for (LinkedList<LinkedList<Double>> c : geometry.coordinates) {
                count_ = 0;
                for (LinkedList p : c) {
                    if (count_ > 0) {
                        buffer.append(", ");
                    }
                    buffer.append(p.get(0)).append(" ").append(p.get(1));
                    count_++;
                }
            }
            buffer.append("))'");
        }
        return buffer.toString();
    }

    public String toGeomTextTransform() {
        return "ST_Transform(ST_GeomFromText(" + toGeomText() + ", 4326), 32717)";
    }
}
