from flask import Flask, request, jsonify
from gpt4all import GPT4All

app = Flask(__name__)

# Load your GPT4All model
model_path = r"D:\self_project\Chatbot\gpt4all_backend\models\gpt4all-falcon-Q3_K_M.gguf"
gptj = GPT4All(model_path)

@app.route("/generate", methods=["POST"])
def generate():
    data = request.get_json()
    message = data.get("message", "")
    
    if not message:
        return jsonify({"reply": "No message received"}), 400

    # Generate response with bigger limit
    response = gptj.generate(
        message,
        max_tokens=1000,   # ⬅️ increase max output length
        temp=0.7,          # ⬅️ controls creativity
        top_k=40,          # ⬅️ better sampling
    )

    # If reply looks cut, ask model to continue
    if response and not response.strip().endswith((".", "?", "!", "\"")):
        continuation = gptj.generate("Continue.", max_tokens=1000, temp=0.7, top_k=40)
        response = response + " " + continuation

    return jsonify({"reply": response})

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5005)
