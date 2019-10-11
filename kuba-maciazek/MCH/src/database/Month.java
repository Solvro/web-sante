package database;

public enum Month {
    JANUARY {
        @Override
        public String getCode() {
            return "01";
        }

            /*@Override
            public String getLabel() {
                return "January";
            }*/

        @Override
        public String toString() {
            return "January";
        }
    },
    FEBRUARY {
        @Override
        public String getCode() {
            return "02";
        }

            /*@Override
            public String getLabel() {
                return "February";
            }*/

        @Override
        public String toString() {
            return "February";
        }
    },
    MARCH {
        @Override
        public String getCode() {
            return "03";
        }

            /*@Override
            public String getLabel() {
                return "March";
            }*/

        @Override
        public String toString() {
            return "March";
        }
    },
    APRIL {
        @Override
        public String getCode() {
            return "04";
        }

            /*@Override
            public String getLabel() {
                return "April";
            }*/

        @Override
        public String toString() {
            return "April";
        }
    },
    MAY {
        @Override
        public String getCode() {
            return "05";
        }

            /*@Override
            public String getLabel() {
                return "May";
            }*/

        @Override
        public String toString() {
            return "May";
        }
    },
    JUNE {
        @Override
        public String getCode() {
            return "06";
        }

            /*@Override
            public String getLabel() {
                return "June";
            }*/

        @Override
        public String toString() {
            return "June";
        }
    },
    JULY {
        @Override
        public String getCode() {
            return "07";
        }

            /*@Override
            public String getLabel() {
                return "July";
            }*/

        @Override
        public String toString() {
            return "July";
        }
    },
    AUGUST {
        @Override
        public String getCode() {
            return "08";
        }

            /*@Override
            public String getLabel() {
                return "August";
            }*/

        @Override
        public String toString() {
            return "August";
        }
    },
    SEPTEMBER {
        @Override
        public String getCode() {
            return "09";
        }

            /*@Override
            public String getLabel() {
                return "September";
            }*/

        @Override
        public String toString() {
            return "September";
        }
    },
    OCTOBER {
        @Override
        public String getCode() {
            return "10";
        }

            /*@Override
            public String getLabel() {
                return "October";
            }*/

        @Override
        public String toString() {
            return "October";
        }
    },
    NOVEMBER {
        @Override
        public String getCode() {
            return "11";
        }

            /*@Override
            public String getLabel() {
                return "November";
            }*/

        @Override
        public String toString() {
            return "November";
        }
    },
    DECEMBER {
        @Override
        public String getCode() {
            return "12";
        }

            /*@Override
            public String getLabel() {
                return "December";
            }*/

        @Override
        public String toString() {
            return "December";
        }
    };

    public String getCode() {
        return "";
    }

        /*public String getLabel() {
            return "";
        }*/

    public  static String getMonth(String code) {
        for (Month month: Month.values()) {
            if (month.getCode().equals(code)) {
                return month.toString();
            }
        }
        return "";
    }


    @Override
    public String toString() {
        return "";
    }
}
