
Android Build/CI – Build Performance Problems

1. Dimension Resource Invalidation

Problem Statement: Changing dimens.xml triggers unnecessary downstream code compilation.

Expected Outcome: Reuse unchanged bytecode while Android correctly resolves updated dimensions and measures views.

2. Theme Inheritance Resolution

Problem Statement: Modifying a parent style triggers excessive rebuilding of dependent UI modules.

Expected Outcome: Minimize rebuilds while preserving Android's theme inheritance and attribute precedence.

3. Custom View Attribute Regeneration

Problem Statement: Modifying attrs.xml unnecessarily regenerates unrelated resource symbols and classes.

Expected Outcome: Regenerate only affected outputs while ensuring correct obtainStyledAttributes() behaviour.

4. Layout Structure Invalidation

Problem Statement: Rearranging views in XML triggers unnecessary View Binding regeneration and compilation.

Expected Outcome: Reuse unchanged binding contracts while ensuring correct framework layout inflation.

5. Vector Drawable Compilation

Problem Statement: Changing vector path data triggers excessive resource processing and downstream rebuilds.

Expected Outcome: Recompile affected resources while Android renders the correct vector geometry.

6. Resource ID Reassignment

Problem Statement: Adding or removing resources causes widespread resource symbol and bytecode invalidation.

Expected Outcome: Minimize recompilation while ensuring Android resolves every resource ID correctly.

7. Configuration-Specific Resource Processing

Problem Statement: Changing layout-land unnecessarily triggers processing of unrelated resources.

Expected Outcome: Limit recompilation while ensuring Android selects the correct configuration-specific layout.

8. Data Binding Expression Regeneration

Problem Statement: Changing a single binding expression regenerates unrelated binding implementations.

Expected Outcome: Regenerate affected bindings while preserving correct runtime view updates.

9. Font Resource Invalidation

Problem Statement: Replacing a font resource triggers unnecessary application code compilation.

Expected Outcome: Update affected resources while preserving correct framework text measurement, glyph rendering and line wrapping.

10. Drawable State Resolution

Problem Statement: Modifying drawable selectors triggers excessive resource and code processing.

Expected Outcome: Minimize rebuilding while Android correctly renders pressed, focused and disabled states.

11. Animation Resource Compilation

Problem Statement: Changing animator XML triggers unnecessary downstream compilation.

Expected Outcome: Update affected resources while Android executes correct animation timing, interpolation and transitions.

12. Resource Overlay Precedence

Problem Statement: CI repeatedly processes unchanged flavor-specific resource overlays.

Expected Outcome: Reuse unaffected outputs while Android resolves the correct effective resources for each variant.

13. Resource Shrinking Performance

Problem Statement: Minor rendering changes trigger expensive whole-application resource reachability analysis.

Expected Outcome: Reduce repeated analysis without removing resources required during runtime inflation and rendering.

14. Compose Compiler Invalidation

Problem Statement: Changing a composable implementation triggers excessive dependent-module recompilation.

Expected Outcome: Minimize compilation while preserving correct composition, recomposition and state-driven rendering.

15. Screenshot Test Invalidation

Problem Statement: A shared rendering resource change triggers thousands of unrelated screenshot tests in CI.

Expected Outcome: Execute only affected tests without missing actual framework-level rendering regressions.

16. Density-Specific Bitmap Processing

Problem Statement: Replacing one density-specific bitmap triggers unnecessary processing of unrelated assets.

Expected Outcome: Reprocess affected assets while Android correctly selects and scales images across screen densities.

17. Localization Resource Invalidation

Problem Statement: Modifying a translated string triggers excessive resource processing and test execution.

Expected Outcome: Limit rebuilding while preserving correct locale resolution, text measurement and RTL rendering.

18. Dynamic Feature Resource Packaging

Problem Statement: Changing a dynamic feature layout triggers unnecessary base application rebuilding.

Expected Outcome: Update affected feature artifacts while Android correctly resolves and inflates resources after split installation.

19. Manifest-Driven Window Rendering

Problem Statement: Changing an activity theme or window configuration triggers unnecessary code compilation.

Expected Outcome: Update affected artifacts while Android correctly applies window styling, insets and configuration.

20. Nine-Patch Image Compilation

Problem Statement: Changing nine-patch stretch regions or padding markers triggers unrelated resource processing.

Expected Outcome: Recompile affected resources while Android correctly calculates stretching, padding and view dimensions.

Common Acceptance Criteria

- Demonstrate measurable build and CI performance improvements.
- Eliminate unnecessary compilation, generation and resource processing.
- Preserve correctness across build variants and device configurations.
- Ensure incremental, clean and cache-restored builds produce equivalent runtime rendering behaviour for identical inputs.
- Validate correctness through actual Android framework behaviour rather than relying solely on Gradle's up-to-date or cache verdicts.

Note: These are proposed engineering problem statements, not verified defects in a specific Android Gradle Plugin version.
