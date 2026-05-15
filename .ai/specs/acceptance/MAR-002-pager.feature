Feature: MAR-002 — Pager (infinite-scroll pagination for the heroes list)

  As a user browsing Marvel heroes
  I want the list to keep loading as I scroll
  So that I can reach the whole catalog, not just the first page

  Background:
    Given the Marvel API is reachable with valid auth params
    And the page size is 20

  Scenario: First load fetches page zero
    Given a fresh launch of the heroes screen
    When the view model's first load runs
    Then the service is called with offset 0 and limit 20
    And the adapter shows the first 20 heroes in API order

  Scenario: Scrolling near the end loads the next page and appends
    Given the first page of 20 heroes is displayed
    When the last visible item is within 5 positions of the end
    Then loadNextPage() requests offset 20 with limit 20
    And the 20 new heroes are appended after the existing 20
    And no already-loaded hero is removed or reordered

  Scenario: Concurrent scroll does not double-fetch
    Given a page request for offset 20 is in flight
    When another scroll event would trigger loadNextPage()
    Then no second request is sent until the first completes

  Scenario: Reaching the end of the catalog stops paging
    Given the API reports total = 25
    And 25 heroes are already loaded (offset 20 returned 5)
    When the user scrolls to the end again
    Then loadNextPage() is a no-op
    And no further request is sent

  Scenario: Loading state reflects in-flight requests only
    Given no request is in flight
    Then isLoading is false
    When loadNextPage() starts a request
    Then isLoading is true
    And isLoading returns to false when the page resolves

  Scenario: First screenful is unchanged from pre-pager behavior
    Given the pager implementation is in place
    When the screen first loads
    Then the first 20 heroes and their order match the pre-MAR-002 behavior
