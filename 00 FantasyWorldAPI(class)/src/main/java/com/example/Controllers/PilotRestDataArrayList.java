package com.example.Controllers;

import java.util.ArrayList;
import java.util.List;

import com.example.Models.*;
import org.springframework.stereotype.Service;

// NOTE: ITER PATTERN ONLY IMPLEMENTED ON PILOT - SAME AS KATA1
public class PilotRestDataArrayList implements PilotDataStrategy {
    private final ArrayList<Pilot> pilots = new ArrayList<>();

    private List<Pilot> prior_list_state = null;

    // would realistically be a part of the PilotDataStrategy interface, but I don't want to update the children
    // @Override
    public String restore() {
        if (prior_list_state != null) {
            pilots.clear();
            pilots.addAll(prior_list_state);
            prior_list_state = null;
            return "Pilot List Restored";
        }

        return "Nothing to undo";
    }

    @Override
    public String add(Pilot pilot) {
//        if (pilots.stream().filter(i -> i.getPilot_id() == pilot.getPilot_id()).findFirst().orElse(null) == null) {
//            pilots.add(pilot);
//            return "Pilot Added";
//            } else {
//        return "Id Conflict";
//    }

        prior_list_state = new ArrayList<>(pilots);

        PilotIterator iter = new PilotIterator(pilots);

        while (iter.hasNext()) {
            Pilot current = iter.next();
            if (current.getPilot_id() == pilot.getPilot_id()) {
                return "Id Conflict";
            }
        }

        pilots.add(pilot);
        return "Pilot Added";
    }

    @Override
    public ArrayList<Pilot> getAll() {
        return pilots;
    }

    @Override
    public Pilot getById(int id) {
//        return pilots.stream().filter(pilot -> pilot.getPilot_id() == id).findFirst().orElse(null);
        PilotIterator iter = new PilotIterator(pilots);

        while (iter.hasNext()) {
            Pilot pilot = iter.next();
            if (pilot.getPilot_id() == id) {
                return pilot;
            }
        }

        return null;
    }

    @Override
    public Pilot update(Pilot pilot) {
//        Pilot temp_pilot = pilots.stream().filter(i -> i.getPilot_id() == pilot.getPilot_id()).findFirst().orElse(null);

        prior_list_state = new ArrayList<>(pilots);

        PilotIterator iter = new PilotIterator(pilots);
        Pilot temp_pilot = null;

        while (iter.hasNext()) {
            Pilot current = iter.next();
            if (current.getPilot_id() == pilot.getPilot_id()) {
                temp_pilot = current;
                break;
            }
        }

        if (temp_pilot != null) {
            pilots.remove(temp_pilot);
            pilots.add(pilot);
            return pilot;
        }

        return null;
    }

    @Override
    public String deleteById(int id) {
        prior_list_state = new ArrayList<>(pilots);

//        return pilots.removeIf(pilot -> pilot.getPilot_id() == id) ? "Removed" : "Not Found";
        PilotIterator iter = new PilotIterator(pilots);

        while (iter.hasNext()) {
            Pilot current = iter.next();
            if (current.getPilot_id() == id) {
                pilots.remove(current);
                return "Removed";
            }
        }

        return "Not Found";
    }
}
