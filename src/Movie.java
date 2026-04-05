public class Movie {
        private String name;
        public Movie(String name) {
            this.name = name;
        }
        public Movie() {
            this.name = null;
        }
        public String getName() {
            return name;
        }
        public void setName(String name) {
        this.name = name;
        }
    @Override
    public String toString() {
        return "Movie{" +
                "name='" + name + '\'' +
                '}';
    }
}
