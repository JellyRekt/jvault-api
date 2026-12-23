package net.milkbowl.vault2.economy;

import org.junit.Test;

import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;

public class AccountLockDefaultsTest {

  private final Economy economy = new MinimalEconomy();

  @Test
  public void providerThatDoesNotImplementLockingReportsNoSupport() {
    assertFalse(economy.supportsAccountLock());
  }

  @Test
  public void providerThatDoesNotImplementLockingThrowsWithoutRunningTheCallback() {
    final AtomicBoolean callbackRan = new AtomicBoolean();

    assertThrows(UnsupportedOperationException.class, () ->
        economy.withAccountLock("TestPlugin", UUID.randomUUID(), Duration.ofSeconds(1), () -> {
          callbackRan.set(true);
          return null;
        }));

    assertFalse(callbackRan.get());
  }
}
