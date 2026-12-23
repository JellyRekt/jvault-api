package net.milkbowl.vault2.economy;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * A provider that implements only what the interface requires, so tests can check the defaults an
 * existing provider inherits. Apart from its name, every method it had to implement fails the test if
 * it's called.
 */
class MinimalEconomy implements Economy {

  @Override
  public boolean isEnabled() {
    throw notExpected();
  }

  @Override
  public String getName() {
    return "MinimalEconomy";
  }

  @Override
  public boolean hasSharedAccountSupport() {
    throw notExpected();
  }

  @Override
  public boolean hasMultiCurrencySupport() {
    throw notExpected();
  }

  @Override
  public int fractionalDigits(String pluginName) {
    throw notExpected();
  }

  @Override
  public String format(BigDecimal amount) {
    throw notExpected();
  }

  @Override
  public String format(String pluginName, BigDecimal amount) {
    throw notExpected();
  }

  @Override
  public String format(BigDecimal amount, String currency) {
    throw notExpected();
  }

  @Override
  public String format(String pluginName, BigDecimal amount, String currency) {
    throw notExpected();
  }

  @Override
  public boolean hasCurrency(String currency) {
    throw notExpected();
  }

  @Override
  public String getDefaultCurrency(String pluginName) {
    throw notExpected();
  }

  @Override
  public String defaultCurrencyNamePlural(String pluginName) {
    throw notExpected();
  }

  @Override
  public String defaultCurrencyNameSingular(String pluginName) {
    throw notExpected();
  }

  @Override
  public Collection<String> currencies() {
    throw notExpected();
  }

  @Override
  public boolean createAccount(UUID accountID, String name) {
    throw notExpected();
  }

  @Override
  public boolean createAccount(UUID accountID, String name, boolean player) {
    throw notExpected();
  }

  @Override
  public boolean createAccount(UUID accountID, String name, String worldName) {
    throw notExpected();
  }

  @Override
  public boolean createAccount(UUID accountID, String name, String worldName, boolean player) {
    throw notExpected();
  }

  @Override
  public Map<UUID, String> getUUIDNameMap() {
    throw notExpected();
  }

  @Override
  public Optional<String> getAccountName(UUID accountID) {
    throw notExpected();
  }

  @Override
  public boolean hasAccount(UUID accountID) {
    throw notExpected();
  }

  @Override
  public boolean hasAccount(UUID accountID, String worldName) {
    throw notExpected();
  }

  @Override
  public boolean renameAccount(UUID accountID, String name) {
    throw notExpected();
  }

  @Override
  public boolean renameAccount(String pluginName, UUID accountID, String name) {
    throw notExpected();
  }

  @Override
  public boolean deleteAccount(String pluginName, UUID accountID) {
    throw notExpected();
  }

  @Override
  public boolean accountSupportsCurrency(String pluginName, UUID accountID, String currency) {
    throw notExpected();
  }

  @Override
  public boolean accountSupportsCurrency(String pluginName, UUID accountID, String currency,
      String world) {
    throw notExpected();
  }

  @Override
  public BigDecimal getBalance(String pluginName, UUID accountID) {
    throw notExpected();
  }

  @Override
  public BigDecimal getBalance(String pluginName, UUID accountID, String world) {
    throw notExpected();
  }

  @Override
  public BigDecimal getBalance(String pluginName, UUID accountID, String world, String currency) {
    throw notExpected();
  }

  @Override
  public boolean has(String pluginName, UUID accountID, BigDecimal amount) {
    throw notExpected();
  }

  @Override
  public boolean has(String pluginName, UUID accountID, String worldName, BigDecimal amount) {
    throw notExpected();
  }

  @Override
  public boolean has(String pluginName, UUID accountID, String worldName, String currency,
      BigDecimal amount) {
    throw notExpected();
  }

  @Override
  public EconomyResponse withdraw(String pluginName, UUID accountID, BigDecimal amount) {
    throw notExpected();
  }

  @Override
  public EconomyResponse withdraw(String pluginName, UUID accountID, String worldName, BigDecimal
      amount) {
    throw notExpected();
  }

  @Override
  public EconomyResponse withdraw(String pluginName, UUID accountID, String worldName, String
      currency, BigDecimal amount) {
    throw notExpected();
  }

  @Override
  public EconomyResponse deposit(String pluginName, UUID accountID, BigDecimal amount) {
    throw notExpected();
  }

  @Override
  public EconomyResponse deposit(String pluginName, UUID accountID, String worldName, BigDecimal
      amount) {
    throw notExpected();
  }

  @Override
  public EconomyResponse deposit(String pluginName, UUID accountID, String worldName, String
      currency, BigDecimal amount) {
    throw notExpected();
  }

  @Override
  public boolean createSharedAccount(String pluginName, UUID accountID, String name, UUID owner) {
    throw notExpected();
  }

  @Override
  public boolean isAccountOwner(String pluginName, UUID accountID, UUID uuid) {
    throw notExpected();
  }

  @Override
  public boolean setOwner(String pluginName, UUID accountID, UUID uuid) {
    throw notExpected();
  }

  @Override
  public boolean isAccountMember(String pluginName, UUID accountID, UUID uuid) {
    throw notExpected();
  }

  @Override
  public boolean addAccountMember(String pluginName, UUID accountID, UUID uuid) {
    throw notExpected();
  }

  @Override
  public boolean addAccountMember(String pluginName, UUID accountID, UUID uuid,
      AccountPermission... initialPermissions) {
    throw notExpected();
  }

  @Override
  public boolean removeAccountMember(String pluginName, UUID accountID, UUID uuid) {
    throw notExpected();
  }

  @Override
  public boolean hasAccountPermission(String pluginName, UUID accountID, UUID uuid,
      AccountPermission permission) {
    throw notExpected();
  }

  @Override
  public boolean updateAccountPermission(String pluginName, UUID accountID, UUID uuid,
      AccountPermission permission, boolean value) {
    throw notExpected();
  }

  private static AssertionError notExpected() {
    return new AssertionError("The test didn't expect a call to this method");
  }
}
