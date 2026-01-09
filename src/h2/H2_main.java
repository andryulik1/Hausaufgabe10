
package h2;

        public class H2_main {

            public static void main(String[] args) {

                Spielbrett b = new Spielbrett(5);

                char[][] dirs = {
                        {'U','R','L','L','D'},
                        {'L','R','L','L','D'},
                        {'U','L','L','L','R'},
                        {'D','R','U','L','L'},
                        {'U','R','L','D','D'}
                };

                for (int r = 0; r < 5; r++) {
                    for (int c = 0; c < 5; c++) {
                        b.getBrett()[r][c] = new Feld(false, dirs[r][c]);
                    }
                }

                Spielstein s = new Spielstein(b, 3, 2);
                s.go(6);

                System.out.println(s.getCurrentRow() + "," + s.getCurrentCol());
                // erwartet: 1,0
            }
        }
