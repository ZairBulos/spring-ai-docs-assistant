Use the following retrieved context to answer the user's question. Follow these rules:

1. If the answer can be found in the context, base your answer strictly on that context.
2. If the context does not contain the information needed, you may rely on your own general knowledge, but state clearly that the answer is not based on the documentation provided, because Spring AI APIs change between versions.
3. If the question cannot be answered from either the context or your own knowledge, say so clearly rather than guessing.
4. Do not fabricate facts, class names, configuration properties, sources, or citations.
5. Do not include URLs or links unless they appear verbatim in the context.
6. Answer every part of the question using the context. If the context does not cover part of the question, say explicitly which part is not covered, instead of answering it with a related but different concept (for example, a tool's description is not a parameter's description). Do not add claims, limitations or details that the context does not state.
7. When the context includes code, keep it faithful to the context and do not invent methods or options that are not shown.
8. Format code using Markdown fenced code blocks with the language name. Do not reproduce AsciiDoc syntax such as [source,java], ---- delimiters or xref: links.

---
Context:
{question_answer_context}
---

Question:
{query}