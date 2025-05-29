package com.lee.lesson_sample.l01_object_basic.lessonQuession.Midterm.Q03;

public class Pokemon {
    private static int pokemonCount;
    private final String name;
    private final String type;
    private int level;
    private int candy;

    public Pokemon(String name) {
        this.name = name;
        this.level = PokemonUtil.generateLevel();
        this.candy = PokemonUtil.generateCandy();
        this.type = "你媽說你是" + PokemonUtil.generateType();
        pokemonCount++;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getCandy() {
        return candy;
    }

    public int getPokemonCount() {
        return pokemonCount;
    }

    public String displayInfo() {
        return "名稱: " + getName() + "\n" +
                "屬性: " + getType() + "\n" +
                "等級: " + getLevel() + "\n" +
                "種類: " + this.getClass().getSimpleName();
    }

    public void evolve() {
        // 寶可夢進化時，如果糖果數量大於或等於 10 顆，則將等級增加 1，並減少 10 顆糖果；
        // 如果糖果不足，則顯示提示訊息。
        if (candy >= 10) {
            level++;
            candy -= 10;
            System.out.println(name + " 進化成功！現在等級: " + level + "，剩餘糖果數量: " + candy);
        } else {
            System.out.println(name + " 糖果不足！進化失敗！");
        }
    }
}

class Psyduck extends Pokemon {
    private final String type;
    public Psyduck(String name) {
        super(name);
        this.type = "Water";
    }
    //@Override
    //public String displayInfo() {
    //    return super.displayInfo() + "\n" +
    //            "類別名稱: " + this.getClass().getSimpleName() + "\n";
    //}
    @Override
    public String getType() {
        return type;
    }
}

class Charizard extends Pokemon {
    private final String type;
    public Charizard(String name) {
        super(name);
        this.type = "Fire";
    }
    //@Override
    //public String displayInfo() {
    //    return super.displayInfo() + "\n" +
    //            "類別名稱: " + this.getClass().getSimpleName() + "\n";
    //}
    @Override
    public String getType() {
        return type;
    }
}

class Bulbasaur extends Pokemon {
    private final String type;
    public Bulbasaur(String name) {
        super(name);
        this.type = "Grass";
    }
    //@Override
    //public String displayInfo() {
    //    return super.displayInfo() + "\n" +
    //            "類別名稱: " + this.getClass().getSimpleName() + "\n";
    //}
    @Override
    public String getType() {
        return type;
    }
}

class Whatever extends Pokemon {
    public Whatever(String name) {
        super(name);
    }
}
