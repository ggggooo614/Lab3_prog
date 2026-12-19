package entities;

import enums.Mood;
import enums.Size;
import enums.View;
import exceptions.CannotPlaceException;
import exceptions.CharacterNotFoundException;
import interfaces.Flyable;
import interfaces.SpaceElement;
import interfaces.Wearable;
import items.Item;
import records.Disguise;
import space.House;
import space.Room;
import space.Space;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Random;

public class Malysh extends Person {
    private final Random random;

    public Malysh(String name, Random random) {
        super(name, Size.MEDIUM);
        this.random = random;
    }

    //ищет обект по случайным комнатам и возврощает ту где он нашелся
    public Space search(SpaceElement target, House house) throws CharacterNotFoundException {
        List<SpaceElement> rooms = new ArrayList<>(house.getContents());
        Collections.shuffle(rooms, random);
        int checked = 0;
        for (SpaceElement e : rooms) {
            if (!(e instanceof Room room)) {
                continue;
            }
            if (!room.equals(location)) {
                try {
                    moveTo(room);
                } catch (CannotPlaceException ex) {
                    System.out.println(ex.getMessage());
                    continue;
                }
            }
            checked++;
            if (room.findElement(target)) {
                return room;
            }
            System.out.println("Здесь " + target.getName() + "а нет.");
            setMood(Mood.WORRIED);
        }
        throw new CharacterNotFoundException(target.getName(), checked);
    }

    /** Пытается узнать фигуру. Чем сильнее маскировка, тем меньше шанс. */
    public boolean recognize(Karlsson figure) {
        Disguise d = figure.getDisguise();
        int chance = 80 - d.strength() * 20;
        for (Wearable w : new Wearable[]{d.headwear(), d.cloak()}) {
            if (w instanceof Item i && i.getOwner() instanceof Mom) {
                chance += 10;
                System.out.println(name + " замечает знакомую вещь: " + i.getName() + ".");
            }
        }
        boolean recognized = random.nextInt(100) < chance;
        if (recognized) {
            System.out.println("По всей вероятности, это и был " + figure.getName() + ".");
            setMood(Mood.DETERMINED);
        } else {
            System.out.println(name + " не узнаёт фигуру: " + figure.describe() + ".");
            setMood(Mood.CONFUSED);
        }
        return recognized;
    }

    public void watch(Flyable flyer) {
        if (flyer.isFlying()) {
            System.out.println(name + " глядит ей вслед, не зная, что предпринять.");
            setMood(Mood.CONFUSED);
        } else {
            System.out.println(name + " смотрит на фигуру, которая так и не улетела.");
        }
    }

    /** Ищет комнату с окном на нужную сторону, кроме той, где стоит сам. */
    public Optional<Room> findViewpoint(House house, View side) {
        List<Room> candidates = new ArrayList<>();
        for (Room r : house.roomsFacing(side)) {
            if (!r.equals(location)) {
                candidates.add(r);
            }
        }
        if (candidates.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(candidates.get(random.nextInt(candidates.size())));
    }

    @Override
    public String describe() {
        return "мальчик, который " + mood.getTitle();
    }
}
