package net.milkbowl.vault2.economy;

import org.junit.Test;

import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;

public class AccountLockDefaultsTest {

  private final Economy economy = new MinimalEconomy();

  @Test
  public void supportsAccountLock_byDefault_returnsFalse() {
    assertFalse(economy.supportsAccountLock());
  }

  @Test
  public void withAccountLock_byDefault_throwsWithoutRunningCallback() {
    final AtomicBoolean callbackRan = new AtomicBoolean();

    assertThrows(UnsupportedOperationException.class, () ->
        economy.withAccountLock("TestPlugin", UUID.randomUUID(), Duration.ofSeconds(1), () -> {
          callbackRan.set(true);
          return null;
        }));

    assertFalse(callbackRan.get());
  }

  @Test
  public void withAccountLock_byDefault_namesTheProviderInTheException() {
    final UnsupportedOperationException exception = assertThrows(UnsupportedOperationException.class, () ->
        economy.withAccountLock("TestPlugin", UUID.randomUUID(), Duration.ofSeconds(1), () -> null));

    assertEquals("MinimalEconomy does not support locking accounts", exception.getMessage());
  }
}
