record MenuItem(String name,double price,int prepMinutes){}
class Restaurant {
    private String   name;
    private int      opensAt;
    private int      closesAt;
    private boolean isOpenAt(int hour){return hour>=opensAt&&hour<closesAt;}
    private MenuItem find(String dish){for(MenuItem m:menu)if(m.name().equals(dish))return m;throw new IllegalArgumentException(dish);}
    Restaurant(String name,int opensAt,int closesAt){this.name=name;this.opensAt=opensAt;this.closesAt=closesAt;}
    private List<MenuItem> menu=new ArrayList<>();
    void add(MenuItem item){menu.add(item);}
    String quote(List<String> dishes,int hour){
        int minutes=0;
        double total=0;
        if(!isOpenAt(hour))return name+": closed at "+hour+"h";
        for(String d:dishes){MenuItem m=find(d);total+=m.price();minutes=Math.max(minutes,m.prepMinutes());}
        return name+": "+"%.2f".formatted(total)+" euros, ready in "+(minutes+PACKING_MINUTES)+" min";
    }
    private static final int PACKING_MINUTES=5;
}
void main(){
Restaurant roma=new Restaurant("Pizza Roma",11,23);
roma.add(new MenuItem("Margherita",9.50,12));roma.add(new MenuItem("Tiramisu",4.00,5));
IO.println(roma.quote(List.of("Margherita","Margherita","Tiramisu"),20));
IO.println(roma.quote(List.of("Tiramisu"),23));
}
