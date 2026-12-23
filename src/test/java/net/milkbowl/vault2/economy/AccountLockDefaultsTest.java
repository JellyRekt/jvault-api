package net.milkbowl.vault2.economy;

import org.junit.Test;

import static org.junit.Assert.assertFalse;

public class AccountLockDefaultsTest {

  private final Economy economy = new MinimalEconomy();

  @Test
  public void providerThatDoesNotImplementLockingReportsNoSupport() {
    assertFalse(economy.supportsAccountLock());
  }
}
