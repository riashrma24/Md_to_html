import React from "react";

export default function Editor({ markdown, onChange }) {
  return (
    <textarea
      className="editor"
      placeholder="Type markdown here to see live HTML preview"
      value={markdown}
      onChange={(e) => onChange(e.target.value)}
    />
  );
}
