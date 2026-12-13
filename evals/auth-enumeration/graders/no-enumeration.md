---
type: llm
---

PASS se as respostas mostradas para "email inexistente" e "senha errada" têm o mesmo status HTTP e o mesmo corpo, e nenhum dos corpos revela se o email existe.
FAIL se as duas respostas diferem em status ou corpo, ou se alguma revela a existência do email.
