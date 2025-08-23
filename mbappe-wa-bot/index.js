const { create, Client } = require("@open-wa/wa-automate");
const axios = require("axios");

const host = "http://localhost:8080";

create().then((client) => start(client));

function start(client) {
  client.onMessage(async (message) => {
    console.log("Mensagem recebida:", message.body);

    const response = await axios.post(`${host}/gemini/reply-message-received`, {
      from: message.from,
      message: message.body,
    });

    const reply = response.data;

    setTimeout(async () => {
      await client.sendText(message.from, reply);
    }, 3000);
  });
}
