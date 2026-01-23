package net.liopyu.hytools.tests;

import com.hypixel.hytale.server.core.event.events.BootEvent;
import com.hypixel.hytale.server.core.event.events.ecs.BreakBlockEvent;
import net.liopyu.neotale.api.eventbus.EventBusSubscriber;
import net.liopyu.neotale.api.events.SubscribeEvent;

@EventBusSubscriber
public class Tests {
    @SubscribeEvent
    public static void onBoot(BootEvent e) {
        System.out.println("Boot Event Fired!");
    }

    @SubscribeEvent
    public static void onBreak(BreakBlockEvent e) {
        System.out.println("Broke a block!");
    }

    @SubscribeEvent
    public static void onBreak2(BreakBlockEvent e) {
        System.out.println("Broke a block2!");
    }

}
