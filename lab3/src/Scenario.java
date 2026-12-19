import entities.Karlsson;
import entities.Malysh;
import entities.Mom;
import enums.Color;
import enums.Pattern;
import enums.RoomType;
import enums.View;
import exceptions.BroomNotMountedException;
import exceptions.CannotPlaceException;
import exceptions.CharacterNotFoundException;
import exceptions.TakeOffException;
import interfaces.SpaceElement;
import items.Apron;
import items.Broom;
import items.Headscarf;
import items.Phone;
import records.Evening;
import space.House;
import space.Room;
import space.Sky;
import space.Space;
import space.Window;

import java.time.Month;
import java.util.Optional;
import java.util.Random;

public class Scenario {
    private final Random random;
    private House house;
    private Sky sky;
    private Malysh malysh;
    private Mom mom;
    private Karlsson karlsson;

    private Room livingRoom;
    private Room kitchen;
    private Window kitchenWindow;
    private Phone phone;
    private Broom broom;
    private Headscarf headscarf;
    private Apron apron;

    public Scenario(Random random) {
        this.random = random;
    }

    private boolean chance(int percent) {
        return random.nextInt(100) < percent;
    }

    private void setUp() throws CannotPlaceException {
        Evening evening = new Evening(Month.JUNE, chance(20));
        sky = new Sky(evening);
        house = new House("квартира");

        kitchen = new Room(RoomType.KITCHEN);
        kitchenWindow = new Window("окно кухни", View.YARD, chance(85));
        kitchen.addElement(kitchenWindow);

        livingRoom = new Room(RoomType.LIVING_ROOM);
        View livingView = View.values()[random.nextInt(View.values().length)];
        livingRoom.addElement(new Window("окно гостиной", livingView, false));

        Room malyshRoom = new Room(RoomType.MALYSH_ROOM);
        malyshRoom.addElement(new Window("окно Малыша", View.STREET, false));

        Room hallway = new Room(RoomType.HALLWAY);

        Room bosseRoom = new Room(RoomType.BOSSE_ROOM);
        View bosseView = View.values()[random.nextInt(View.values().length)];
        bosseRoom.addElement(new Window("окно Боссе", bosseView, false));

        for (Room r : new Room[]{kitchen, livingRoom, malyshRoom, hallway, bosseRoom}) {
            house.addElement(r);
        }

        mom = new Mom("Мама");
        malysh = new Malysh("Малыш", random);
        karlsson = new Karlsson("Карлсон");

        phone = new Phone("телефонная трубка", mom);
        broom = new Broom("мамина метла", mom, true);
        Color color = Color.values()[random.nextInt(Color.values().length)];
        headscarf = new Headscarf("мамина косынка", mom, color);
        Pattern pattern = Pattern.values()[random.nextInt(Pattern.values().length)];
        apron = new Apron("мамин передник", mom, pattern);

        livingRoom.addElement(phone);
        livingRoom.addElement(malysh);
        kitchen.addElement(broom);
        kitchen.addElement(headscarf);
        kitchen.addElement(apron);
        kitchen.addElement(karlsson);

        System.out.println("=== Начальное состояние ===");
        System.out.println("Вечер: июнь, " + (evening.raining() ? "идёт дождь" : "дождя нет")
                + "; окно кухни " + (kitchenWindow.isOpen() ? "открыто" : "закрыто")
                + "; окна гостиной выходят " + livingView.getTitle()
                + ", окна комнаты Боссе — " + bosseView.getTitle() + ".");
        System.out.println();
    }

    public void run() {
        try {
            setUp();
        } catch (CannotPlaceException e) {
            System.out.println("Не удалось расставить сцену: " + e.getMessage());
            return;
        }

        // 1. Гостиная
        phone.hangUp();
        try {
            malysh.put(phone, livingRoom);
        } catch (CannotPlaceException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(malysh.getName() + " поглядел, что делает " + karlsson.getName() + ".");
        if (!livingRoom.findElement(karlsson)) {
            System.out.println("Но " + karlsson.getName() + "а нигде не было.");
        }
        System.out.println();

        // 2. Карлсон готовится на кухне
        prepareKarlsson();
        System.out.println();

        // 3. Поиск
        Space found;
        try {
            found = malysh.search(karlsson, house);
        } catch (CharacterNotFoundException e) {
            System.out.println(e.getMessage());
            System.out.println(malysh.getName() + " растерянно садится ждать Карлсона.");
            printFinalState();
            return;
        }
        System.out.println("В конце концов " + malysh.getName() + " прибежал: " + found.getName() + ".");
        System.out.println();

        // 4. Окно
        System.out.println(malysh.getName() + " подошёл к "
                + (kitchenWindow.isOpen() ? "открытому" : "закрытому") + " окну.");
        for (SpaceElement e : malysh.lookAt(kitchenWindow)) {
            if (e instanceof Karlsson k) {
                System.out.println("На подоконнике стоит странная фигура"
                        + (broom.getRider() == k ? " верхом на маминой любимой метле." : "."));
                malysh.recognize(k);
            }
        }
        System.out.println();

        // 5. Взлёт
        tryTakeOff();
        malysh.watch(karlsson);
        System.out.println();

        // 6. Комната Боссе
        if (karlsson.isFlying()) {
            View side = kitchenWindow.getView();
            Optional<Room> viewpoint = malysh.findViewpoint(house, side);
            if (viewpoint.isPresent()) {
                Room target = viewpoint.get();
                System.out.println(malysh.getName() + " бросился: " + target.getName()
                        + ", потому что её окна тоже выходят " + side.getTitle() + ".");
                try {
                    malysh.moveTo(target);
                } catch (CannotPlaceException e) {
                    System.out.println(e.getMessage());
                }
            } else {
                System.out.println("Ни одно другое окно не выходит " + side.getTitle()
                        + ". " + malysh.getName() + " бежит звать маму.");
            }
        }
        printFinalState();
    }

    private void prepareKarlsson() {
        if (chance(85)) {
            karlsson.blackenFace();
        }
        if (chance(85)) {
            karlsson.putOn(headscarf);
        }
        if (chance(85)) {
            karlsson.putOn(apron);
        }
        if (chance(90)) {
            karlsson.mount(broom);
        } else {
            System.out.println(karlsson.getName() + " забывает сесть на метлу.");
        }
        try {
            karlsson.moveTo(kitchenWindow);
        } catch (CannotPlaceException e) {
            System.out.println(e.getMessage());
        }
        if (chance(10)) {
            System.out.println(karlsson.getName() + "у надоело ждать.");
            tryTakeOff();
        }
    }

    /** Взлёт с обработкой обоих видов исключений. */
    private void tryTakeOff() {
        if (karlsson.isFlying()) {
            return;
        }
        try {
            try {
                karlsson.takeOff(sky);
            } catch (BroomNotMountedException e) {
                System.out.println(e.getMessage() + ".");
                karlsson.mount(broom);
                karlsson.takeOff(sky);
            }
        } catch (TakeOffException e) {
            System.out.println(e.getMessage() + ". " + karlsson.getName()
                    + " остаётся на подоконнике.");
        }
    }

    private void printFinalState() {
        System.out.println();
        System.out.println("=== Итог ===");
        System.out.println(malysh);
        System.out.println(karlsson + ": " + karlsson.describe());
        System.out.println(kitchenWindow);
    }
}
