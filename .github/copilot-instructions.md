## Codebase analysis and documentation

This project uses GitNexus and DeepWiki for codebase
analysis and technical documentation.

### GitNexus

- Prefer GitNexus for structural code analysis.
- Use its knowledge graph to identify dependencies,
  relationships, callers and execution flows.
- Check index freshness before relying on the graph.
- Validate graph results against source code.

### DeepWiki

- Technical documentation is stored in docs/wiki/.
- The documentation structure is defined in toc.yaml.
- Use the wiki skill to generate documentation.
- Prefer incremental updates over full regeneration.
- Keep documentation synchronized with source code.
- Include source references and Mermaid diagrams.

### Documentation requirements

- Document classes, interfaces and methods.
- Document method parameters and return types.
- Document dependencies and relationships.
- Document endpoint execution flows.
- Document business rules and exceptions.
- Do not invent undocumented runtime behavior.
- Write documentation in Brazilian Portuguese.
